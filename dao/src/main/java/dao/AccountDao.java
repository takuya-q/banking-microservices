package dao;

import models.Account;
import models.Operation;

import java.util.List;
import java.util.Optional;

public interface AccountDao {
    void save(Account account);

    void update(Account account);

    Optional<Account> findById(Long id);

    Optional<Account> findByAccountNumber(String accountNumber);

    List<Account> findAllByUserId(Long userId);

    List<Operation> findHistoryByAccountNumber(String accountNumber);
}
