package service;

import models.RateDto;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class RateConsumer {
    private static final Logger log = LoggerFactory.getLogger(RateConsumer.class);
    private final Map<String, RateDto> ratesCache = new ConcurrentHashMap<>();

    @KafkaListener(topics = "currency.rates.stream", groupId = "bank-group")
    public void listenRates(RateDto rateDto) {
        ratesCache.put(rateDto.getCurrency(), rateDto);
        log.info("Банк получил обновление курса: {} = {}", rateDto.getCurrency(), rateDto.getRateToRub());
    }

    public RateDto getRateDto(String currency) {
        return ratesCache.get(currency);
    }

    public void updateRate(String currency, RateDto rateDto) {
        ratesCache.put(currency, rateDto);
    }
}
