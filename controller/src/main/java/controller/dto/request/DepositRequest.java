package controller.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(description = "Запрос для зачисления средств")
public class DepositRequest {
    @Schema(description = "Сумма пополнения", example = "4000")
    private BigDecimal amount;
    @Schema(description = "Номер счета зачисления", example = "eb042342-5622-4c58-8dd4-0e04dc629a96")
    private String accountNumber;

    public DepositRequest() {
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }
}
