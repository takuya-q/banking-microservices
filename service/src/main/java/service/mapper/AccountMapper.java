package service.mapper;

import entity.AccountEntity;
import entity.OperationEntity;
import models.Account;
import models.Operation;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class AccountMapper {
    private final UserMapper userMapper;

    public AccountMapper(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public Account mapToDomain(AccountEntity accountEntity) {
        Account account = new Account(accountEntity.getAccountNumber(), userMapper.mapToDomain(accountEntity.getUser()));
        account.setBalance(accountEntity.getBalance());
        account.setId(accountEntity.getId());
        if (accountEntity.getHistory() != null) {
            List<Operation> history = new ArrayList<>();
            for (OperationEntity operationEntity : accountEntity.getHistory()) {
                Operation operation = new Operation(operationEntity.getAmount(), operationEntity.getType()
                        , account);
                operation.setId(operationEntity.getId());
                history.add(operation);
            }
            account.setHistory(history);
        }
        return account;
    }

    public AccountEntity mapToEntity(Account account) {
        AccountEntity accountEntity = new AccountEntity(account.getAccountNumber(),
                userMapper.mapToEntity(account.getUser()));
        accountEntity.setBalance(account.getBalance());
        accountEntity.setId(account.getId());
        return accountEntity;
    }

    public void updateEntityFromDomain(Account account, AccountEntity accountEntity) {
        accountEntity.setBalance(account.getBalance());
        if (account.getHistory() != null) {
            for (Operation operation : account.getHistory()) {
                if (operation.getId() == null) {
                    OperationEntity operationEntity = new OperationEntity(operation.getAmount(), operation.getType()
                            , accountEntity);
                    if (accountEntity.getHistory() == null) {
                        accountEntity.setHistory(new ArrayList<>());
                    }
                    accountEntity.getHistory().add(operationEntity);
                }
            }
        }
    }
}
