package dao;

import entity.AccountEntity;
import entity.OperationEntity;
import models.OperationType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<AccountEntity, Long> {
    List<AccountEntity> findAllByUserId(Long id);

    Optional<AccountEntity> findByAccountNumber(String accountNumber);
}
