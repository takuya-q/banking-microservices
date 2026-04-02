package controller.dto.response;

import java.math.BigDecimal;

public class AccountBalanceResponse {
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
