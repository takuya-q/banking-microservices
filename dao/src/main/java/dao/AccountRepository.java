package dao;

import entity.AccountEntity;
import entity.OperationEntity;
import models.OperationType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<AccountEntity, Long> {
    Object save(AccountEntity accountEntity);

    List<AccountEntity> findAllByTypeAndId(OperationType operationType, Long id);

    List<AccountEntity> findAllByUserId(Long id);

    Optional<AccountEntity> findByAccountNumber(String accountNumber);

    List<OperationEntity> findHistoryByAccountNumber(String accountNumber);
}
