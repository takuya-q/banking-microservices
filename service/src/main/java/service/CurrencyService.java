package service;

import models.RateDto;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.metrics.stats.Rate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.requestreply.KafkaReplyTimeoutException;
import org.springframework.kafka.requestreply.ReplyingKafkaTemplate;
import org.springframework.stereotype.Service;
import service.exceptions.InvalidCurrencyException;
import service.exceptions.RateUnavailableException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.concurrent.ExecutionException;

@Service
public class CurrencyService {
    private final AccountService accountService;
    private final RateConsumer rateConsumer;
    @Value("${rates.cache.max-age-seconds:60}")
    private long maxAgeSeconds;
    private final ReplyingKafkaTemplate<String, String, RateDto> replyingKafkaTemplate;

    public CurrencyService(AccountService accountService, RateConsumer rateConsumer, ReplyingKafkaTemplate<String, String, RateDto> replyingKafkaTemplate) {
        this.accountService = accountService;
        this.rateConsumer = rateConsumer;
        this.replyingKafkaTemplate = replyingKafkaTemplate;
    }

    public BigDecimal getConvertedBalance(String accountNumber, String currency) throws ExecutionException, InterruptedException {
        if (currency == null || currency.length() != 3) {
            throw new InvalidCurrencyException("Код валюты должен состоять из 3 символов");
        }
        String targetCurrency = currency.toUpperCase();
        if (targetCurrency.equals("RUB")) {
            return accountService.getAccountByNumber(accountNumber).getBalance();
        }
        BigDecimal balanceRub = accountService.getAccountByNumber(accountNumber).getBalance();
        RateDto rateDto = rateConsumer.getRateDto(targetCurrency);
        if (rateDto != null && isFresh(rateDto)) {
            return convert(balanceRub, rateDto.getRateToRub());
        }
        ProducerRecord<String, String> record = new ProducerRecord<>("rates.request.topic", targetCurrency, targetCurrency);
        RateDto response;
        try {
            response = replyingKafkaTemplate.sendAndReceive(record).get().value();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RateUnavailableException("Операция прервана при получении курса " + targetCurrency);
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause instanceof KafkaReplyTimeoutException) {
                throw new RateUnavailableException("Не удалось получить курс для валюты: " + targetCurrency +
                        " из-за превыения время ожидания");
            }
            throw new RateUnavailableException("Ошибка при получении курса " + targetCurrency);
        }
        if (response == null || response.getRateToRub() == null) {
            throw new RateUnavailableException("Не удалось получить курс для валюты " + targetCurrency);
        }
        rateConsumer.updateRate(targetCurrency, response);
        return convert(balanceRub, response.getRateToRub());
    }

    private BigDecimal convert(BigDecimal amountRub, BigDecimal rate) {
        return amountRub.divide(rate, 2, RoundingMode.HALF_UP);
    }

    private boolean isFresh(RateDto rateDto) {
        if (rateDto.getTimestamp() == null) {
            return false;
        }
        long seconds = ChronoUnit.SECONDS.between(rateDto.getTimestamp(), LocalDateTime.now());
        return seconds < maxAgeSeconds;
    }
}
