package controller.rest;

import controller.dto.request.DepositRequest;
import controller.dto.request.TransferRequest;
import controller.dto.request.WithdrawRequest;
import controller.dto.response.AccountBalanceResponse;
import controller.dto.response.AccountResponse;
import controller.mapper.AccountDTOMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import models.Account;
import org.springframework.web.bind.annotation.*;
import service.AccountService;

import java.math.BigDecimal;
import java.util.List;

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
    @Operation(summary = "Создать счета")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Счет успешно создан")
            , @ApiResponse(responseCode = "404", description = "Пользователь не найден", content = @Content)})
    public AccountResponse createAccount(@PathVariable("userId") Long userId) {
        Account account = accountService.createAccount(userId);
        return accountDTOMapper.mapToResponse(account);
    }

    @GetMapping("/account/{accountNumber}")
    @Operation(summary = "Получить баланс счета")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Баланс успешно получен")
            , @ApiResponse(responseCode = "404", description = "Счет с таким номером не найден", content = @Content)})
    public AccountBalanceResponse getBalance(@PathVariable("accountNumber") String accountNumber) {
        Account account = accountService.getAccountByNumber(accountNumber);
        return accountDTOMapper.balanceMapToResponse(account);
    }

    @PostMapping("/account/deposit")
    @Operation(summary = "Пополнить счет")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Пополнение счета успешно выполнено")
            , @ApiResponse(responseCode = "400", description = "Введена некоректная сумма (отрицательная)", content = @Content)
            , @ApiResponse(responseCode = "404", description = "Счет не найден в базе", content = @Content)})
    public AccountResponse deposit(@RequestBody DepositRequest depositRequest) {
        accountService.deposit(depositRequest.getAccountNumber(), depositRequest.getAmount());
        Account account = accountService.getAccountByNumber(depositRequest.getAccountNumber());
        return accountDTOMapper.mapToResponse(account);
    }

    @PostMapping("/account/withdraw")
    @Operation(summary = "Снятие средств с счета")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Снятие с счета успешно выполнено")
            , @ApiResponse(responseCode = "400", description = "Введена некоректная сумма (отрицательная)", content = @Content)
            , @ApiResponse(responseCode = "404", description = "Счет не найден в базе", content = @Content)})
    public AccountResponse withdraw(@RequestBody WithdrawRequest withdrawRequest) {
        accountService.withdraw(withdrawRequest.getInitiatorId(), withdrawRequest.getAccountNumber()
                , withdrawRequest.getAmount());
        Account account = accountService.getAccountByNumber(withdrawRequest.getAccountNumber());
        return accountDTOMapper.mapToResponse(account);
    }

    @PostMapping("/account/transfer")
    @Operation(summary = "Перевести средства")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Перевод успешно выполнен")
            , @ApiResponse(responseCode = "400", description = "Введена отрицательная сумма, попытка перевода себе или нехватка средств"
            , content = @Content)
            , @ApiResponse(responseCode = "404", description = "Один из счетов не найден в базе", content = @Content)})
    public AccountResponse transfer(@RequestBody TransferRequest transferRequest) {
        accountService.transfer(transferRequest.getInitiatorId(), transferRequest.getFromAccountNumber()
                , transferRequest.getToAccountNumber(), transferRequest.getAmount());
        Account account = accountService.getAccountByNumber(transferRequest.getFromAccountNumber());
        return accountDTOMapper.mapToResponse(account);
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Получить все счета пользователя")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Список счетов успешно получен")
            , @ApiResponse(responseCode = "404", description = "Пользователь не найден", content = @Content)})
    public List<AccountResponse> getAccountByUserId(@PathVariable("userId") Long userId) {
        List<Account> accountList = accountService.getAccountByUserId(userId);
        return accountDTOMapper.mapToListResponse(accountList);
    }

    @GetMapping("/accounts")
    @Operation(summary = "Получить все счета")
    @ApiResponse(responseCode = "200", description = "Список всех счетов успешно получен")
    public List<AccountResponse> getAllAccounts() {
        List<Account> accountList = accountService.getAllAccounts();
        return accountDTOMapper.mapToListResponse(accountList);
    }
}
