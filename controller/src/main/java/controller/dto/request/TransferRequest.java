package controller.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(description = "Запрос для перевода средств")
public class TransferRequest {
    @Schema(description = "id пользователя инициирующего перевод", example = "3")
    private Long initiatorId;
    @Schema(description = "Номер счета списания", example = "eb042342-5622-4c58-8dd4-0e04dc629a96")
    private String fromAccountNumber;
    @Schema(description = "Номер счета зачисления", example = "66b0d26d-9857-4b2d-bb4c-97a4a15dd31b")
    private String toAccountNumber;
    @Schema(description = "Сумма перевода", example = "5000")
    private BigDecimal amount;

    public TransferRequest() {
    }

    public Long getInitiatorId() {
        return initiatorId;
    }

    public String getFromAccountNumber() {
        return fromAccountNumber;
    }

    public String getToAccountNumber() {
        return toAccountNumber;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setInitiatorId(Long initiatorId) {
        this.initiatorId = initiatorId;
    }

    public void setFromAccountNumber(String fromAccountNumber) {
        this.fromAccountNumber = fromAccountNumber;
    }

    public void setToAccountNumber(String toAccountNumber) {
        this.toAccountNumber = toAccountNumber;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
