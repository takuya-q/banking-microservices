package controller.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(description = "Ответ для получения баланса счета в определенной валюте")
public class CurrencyBalanceResponse {
    @Schema(description = "Баланс счета в определенной ваоюте", example = "100")
    private BigDecimal balance;

    public CurrencyBalanceResponse(BigDecimal balance) {
        this.balance = balance;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}
