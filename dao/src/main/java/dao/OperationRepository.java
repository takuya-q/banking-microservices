package dao;

import entity.OperationEntity;
import models.OperationType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OperationRepository extends JpaRepository<OperationEntity, Long> {
    public List<OperationEntity> findAllByTypeAndAccountId(OperationType operationType, Long accountId);
}
