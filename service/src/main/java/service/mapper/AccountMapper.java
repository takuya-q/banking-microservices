package service.mapper;

import entity.AccountEntity;
import models.Account;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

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
        return account;
    }

    public AccountEntity mapToEntity(Account account) {
        AccountEntity accountEntity = new AccountEntity(account.getAccountNumber(),
                userMapper.mapToEntity(account.getUser()));
        accountEntity.setBalance(account.getBalance());
        accountEntity.setId(account.getId());
        return accountEntity;
    }
}
