package controller.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(description = "Запрос для снятия средств")
public class WithdrawRequest {
    @Schema(description = "Сумма снятия", example = "3000")
    private BigDecimal amount;
    @Schema(description = "id пользователя инициирующего перевод", example = "1")
    private Long initiatorId;
    @Schema(description = "Номер счета снятия", example = "eb042342-5622-4c58-8dd4-0e04dc629a96")
    private String accountNumber;

    public WithdrawRequest() {

    }

    public BigDecimal getAmount() {
        return amount;
    }

    public Long getInitiatorId() {
        return initiatorId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public void setInitiatorId(Long initiatorId) {
        this.initiatorId = initiatorId;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }
}
