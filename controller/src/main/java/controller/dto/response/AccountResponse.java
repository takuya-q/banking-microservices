package controller.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.util.List;

@Schema(description = "Ответ для получения полного объекта счета")
public class AccountResponse {
    @Schema(description = "Id счета", example = "2")
    Long id;
    @Schema(description = "Номер счета", example = "eb042342-5622-4c58-8dd4-0e04dc629a96")
    private String accountNumber;
    @Schema(description = "Баланс данного счета", example = "10000")
    private BigDecimal balance;
    @Schema(description = "Пользователь владеющий данным счетом")
    private UserResponse userResponse;
    @Schema(description = "История операций данного счета")
    private List<OperationResponse> history;

    public AccountResponse() {
    }

    public AccountResponse(Long id, String accountNumber, BigDecimal balance, UserResponse userResponse
            , List<OperationResponse> history) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.userResponse = userResponse;
        this.history = history;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public Long getId() {
        return id;
    }

    public UserResponse getUserResponse() {
        return userResponse;
    }

    public List<OperationResponse> getHistory() {
        return history;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUserResponse(UserResponse userResponse) {
        this.userResponse = userResponse;
    }

    public void setHistory(List<OperationResponse> history) {
        this.history = history;
    }
}
