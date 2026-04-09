package dao;

import entity.OperationEntity;
import models.OperationType;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OperationRepository extends JpaRepository<OperationEntity, Long> {
    @EntityGraph(attributePaths = {"account", "account.user", "account.history"})
    List<OperationEntity> findAllByTypeAndAccountId(OperationType operationType, Long accountId);
}
