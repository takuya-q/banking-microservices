package controller.mapper;

import controller.dto.response.AccountBalanceResponse;
import controller.dto.response.AccountResponse;
import controller.dto.response.OperationResponse;
import models.Account;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class AccountDTOMapper {
    private UserDTOMapper userDTOMapper;

    public AccountDTOMapper(UserDTOMapper userDTOMapper) {
        this.userDTOMapper = userDTOMapper;
    }

    public AccountResponse mapToResponse(Account account) {
        List<OperationResponse> history = account.getHistory() == null ? Collections.emptyList() :
                account.getHistory().stream().map(operation -> new OperationResponse(operation.getAmount()
                        , operation.getType())).collect(Collectors.toList());
        return new AccountResponse(account.getId(), account.getAccountNumber(), account.getBalance()
                , userDTOMapper.mapToResponse(account.getUser()), history);
    }

    public AccountBalanceResponse balanceMapToResponse(Account account) {
        return new AccountBalanceResponse(account.getBalance());
    }

    public List<AccountResponse> mapToListResponse(List<Account> accountList) {
        if (accountList == null) {
            return Collections.emptyList();
        }
        return accountList.stream().map(this::mapToResponse).collect(Collectors.toList());
    }
}
