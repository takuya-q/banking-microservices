package controller.rest;

import controller.dto.response.AccountBalanceResponse;
import controller.dto.response.AccountResponse;
import controller.mapper.AccountDTOMapper;
import models.Account;
import org.springframework.web.bind.annotation.*;
import service.AccountService;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    private final AccountService accountService;
    private final AccountDTOMapper accountDTOMapper;

    public AccountController(AccountService accountService, AccountDTOMapper accountDTOMapper) {
        this.accountService = accountService;
        this.accountDTOMapper = accountDTOMapper;
    }

    @PostMapping("/account/{userId}")
    public AccountResponse createAccount(@PathVariable("userId") Long userId) {
        Account account = accountService.createAccount(userId);
        return accountDTOMapper.mapToResponse(account);
    }

    @GetMapping("/account/{accountNumber}")
    public AccountBalanceResponse getBalance(@PathVariable("accountNumber") String accountNumber) {
        Account account = accountService.getAccountByNumber(accountNumber);
        return accountDTOMapper.balanceMapToResponse(account);
    }

    @GetMapping("/account/{accountNumber}/{amount}")
    public AccountResponse deposit(@PathVariable("accountNumber") String accountNumber,
                                   @PathVariable("amount") BigDecimal amount) {
        Account account = accountService.getAccountByNumber(accountNumber);
        accountService.deposit(accountNumber, amount);
        return accountDTOMapper.mapToResponse(account);
    }

    @GetMapping("/account/{initiatorId}/{accountNumber}/{amount}")
    public AccountResponse withdraw(
            @PathVariable("initiatorId") Long initiatorId,
            @PathVariable("accountNumber") String accountNumber,
            @PathVariable("amount") BigDecimal amount) {
        Account account = accountService.getAccountByNumber(accountNumber);
        accountService.withdraw(initiatorId, accountNumber, amount);
        return accountDTOMapper.mapToResponse(account);
    }

    @GetMapping("/account/{initiatorId}/{fromAccountNumber}/{toAccountNumber}/{amount}")
    public AccountResponse deposit(
            @PathVariable("initiatorId") Long initiatorId,
            @PathVariable("fromAccountNumber") String fromAccountNumber,
            @PathVariable("toAccountNumber") String toAccountNumber,
            @PathVariable("amount") BigDecimal amount) {
        Account account = accountService.getAccountByNumber(fromAccountNumber);
        accountService.transfer(initiatorId, fromAccountNumber, toAccountNumber, amount);
        return accountDTOMapper.mapToResponse(account);
    }
}
