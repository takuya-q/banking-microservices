package models;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Account {
    private Long id;
    private String accountNumber;
    private BigDecimal balance;
    private User user;
    private List<Operation> history = new ArrayList<>();

    public Account() {
    }

    public Account(String accountNumber, User user) {
        this.accountNumber = accountNumber;
        this.user = user;
        this.balance = BigDecimal.ZERO;
    }

    public Long getId() {
        return id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public User getUser() {
        return user;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<Operation> getHistory() {
        return Collections.unmodifiableList(history);
    }

    public void setHistory(List<Operation> history) {
        this.history = history;
    }

    public void addOperation(Operation operation) {
        this.history.add(operation);
    }
}