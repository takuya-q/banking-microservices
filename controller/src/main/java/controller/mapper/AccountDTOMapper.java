package controller.mapper;

import controller.dto.response.AccountBalanceResponse;
import controller.dto.response.AccountResponse;
import models.Account;
import org.springframework.stereotype.Component;

@Component
public class AccountDTOMapper {
    public AccountResponse mapToResponse(Account account) {
        return new AccountResponse(account.getId(), account.getAccountNumber(), account.getBalance(), account.getUser());
    }

    public AccountBalanceResponse balanceMapToResponse(Account account){
        return new AccountBalanceResponse(account.getBalance());
    }
}
