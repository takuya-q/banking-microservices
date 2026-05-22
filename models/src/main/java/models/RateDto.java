package models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class RateDto {
    private String currency;
    private BigDecimal rateToRub;
    private LocalDateTime timestamp;

    public RateDto() {
    }

    public RateDto(String currency, BigDecimal rateToRub, LocalDateTime timestamp) {
        this.currency = currency;
        this.rateToRub = rateToRub;
        this.timestamp = timestamp;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public BigDecimal getRateToRub() {
        return rateToRub;
    }

    public void setRateToRub(BigDecimal rateToRub) {
        this.rateToRub = rateToRub;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
