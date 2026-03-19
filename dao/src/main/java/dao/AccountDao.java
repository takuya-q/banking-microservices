package dao;

import models.Account;

import java.util.Optional;

public interface AccountDao {
    void save(Account account);

    void update(Account account);

    Optional<Account> findById(Long id);

    Optional<Account> findByAccountNumber(String accountNumber);
}
