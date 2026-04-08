package controller.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(description = "Ответ для получения баланса счета")
public class AccountBalanceResponse {
    @Schema(description = "Баланс счета", example = "10000000")
    private BigDecimal balance;

    public AccountBalanceResponse(BigDecimal balance) {
        this.balance = balance;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}
