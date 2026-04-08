package models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Operation {
    private Long id;

    private BigDecimal amount;

    private OperationType type;

    private LocalDateTime timestamp;

    private Account account;

    public Operation() {
    }

    public Operation(BigDecimal amount, OperationType type, Account account) {
        this.amount = amount;
        this.account = account;
        this.type = type;
        this.timestamp = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public OperationType getType() {
        return type;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public Account getAccount() {
        return account;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
