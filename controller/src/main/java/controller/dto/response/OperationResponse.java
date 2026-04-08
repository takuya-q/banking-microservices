package controller.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import models.OperationType;

import java.math.BigDecimal;

@Schema(description = "Ответ для получения типа операции и суммы")
public class OperationResponse {
    @Schema(description = "Сумма участвовавшая в операции", example = "5000")
    private BigDecimal amount;
    @Schema(description = "Тип операции", example = "DEPOSIT")
    private OperationType operationType;

    public OperationResponse() {
    }

    public OperationResponse(BigDecimal amount, OperationType operationType) {
        this.amount = amount;
        this.operationType = operationType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public OperationType getOperationType() {
        return operationType;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public void setOperationType(OperationType operationType) {
        this.operationType = operationType;
    }
}
