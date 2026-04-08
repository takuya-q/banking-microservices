package service.mapper;

import entity.OperationEntity;
import models.Operation;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class OperationMapper {
    private final AccountMapper accountMapper;

    public OperationMapper(AccountMapper accountMapper) {
        this.accountMapper = accountMapper;
    }

    public Operation mapEntityToDomain(OperationEntity operationEntity) {
        return new Operation(operationEntity.getAmount(), operationEntity.getType()
                , accountMapper.mapToDomain(operationEntity.getAccount()));
    }

    public List<Operation> mapEntityListToDomain(List<OperationEntity> operationEntityList) {
        return operationEntityList.stream().map(this::mapEntityToDomain).collect(Collectors.toList());
    }
}
