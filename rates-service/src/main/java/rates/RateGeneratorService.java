package rates;

import models.RateDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.messaging.Message;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class RateGeneratorService {
    private static final Logger log = LoggerFactory.getLogger(RateGeneratorService.class);
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final Map<String, BigDecimal> latestRates = new ConcurrentHashMap<>();

    @Value("${kafka.topic.rates}")
    private String ratesTopic;

    public RateGeneratorService(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Scheduled(fixedRateString = "${rates.update.interval-ms:20000}")
    public void generateAndSendRated() {
        BigDecimal usdRate = generateRandomRate(85.0, 95.0);
        RateDto usdDto = new RateDto("USD", usdRate, LocalDateTime.now());
        kafkaTemplate.send(ratesTopic, usdDto.getCurrency(), usdDto);
        latestRates.put("USD", usdRate);

        BigDecimal eurRate = generateRandomRate(95.0, 105.0);
        RateDto eurDto = new RateDto("EUR", eurRate, LocalDateTime.now());
        kafkaTemplate.send(ratesTopic, eurDto.getCurrency(), eurDto);
        latestRates.put("EUR", eurRate);
        log.info("Отправлены новые курсы: USD = {}, EUR = {}", usdRate, eurRate);
    }

    private BigDecimal generateRandomRate(double min, double max) {
        double randomValue = min + (max - min) * ThreadLocalRandom.current().nextDouble();
        return BigDecimal.valueOf(randomValue).setScale(2, RoundingMode.HALF_UP);
    }

    @KafkaListener(topics = "${kafka.topic.rates.request}", groupId = "rates-service-group")
    @SendTo("rates.reply.topic")
    public Message<RateDto> handleRequest(Message<String> message) {
        String cleanCurrency = message.getPayload().replaceAll("\"", "");
        BigDecimal rate = latestRates.get(cleanCurrency);
        RateDto rateDto = new RateDto(cleanCurrency, rate, LocalDateTime.now());
        if (rate == null) {
            log.warn("Запрошена неизвестная валюта: {}", cleanCurrency);
        } else {
            log.info("Ответ на звпрос курса от банка: {} = {}", cleanCurrency, rate);
        }
        return MessageBuilder.withPayload(rateDto).copyHeaders(message.getHeaders()).build();
    }
}
