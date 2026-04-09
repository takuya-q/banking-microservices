package dao;

import entity.AccountEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<AccountEntity, Long> {
    @EntityGraph(attributePaths = {"user", "history"})
    List<AccountEntity> findAllByUserId(Long id);

    @EntityGraph(attributePaths = {"user", "history"})
    AccountEntity findByAccountNumber(String accountNumber);

    @Override
    @EntityGraph(attributePaths = {"user", "history"})
    List<AccountEntity> findAll();
}
