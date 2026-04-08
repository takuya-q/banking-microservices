package controller.mapper;

import controller.dto.response.OperationResponse;
import models.Operation;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class OperationDTOMapper {
    public List<OperationResponse> mapToOperationListResponse(List<Operation> operationList) {
        return operationList.stream().map(operation -> new OperationResponse(operation.getAmount()
                , operation.getType())).collect(Collectors.toList());
    }
}
