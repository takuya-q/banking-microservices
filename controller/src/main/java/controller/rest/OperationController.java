package controller.rest;

import controller.dto.response.OperationResponse;
import controller.mapper.OperationDTOMapper;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import models.Operation;
import models.OperationType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import service.AccountService;

import java.util.List;

@RestController
@RequestMapping("/api/operation")
public class OperationController {
    private final AccountService accountService;
    private final OperationDTOMapper operationDTOMapper;

    public OperationController(AccountService accountService, OperationDTOMapper operationDTOMapper) {
        this.accountService = accountService;
        this.operationDTOMapper = operationDTOMapper;
    }

    @GetMapping("/operations/filter")
    @io.swagger.v3.oas.annotations.Operation(summary = "Получить все операции с фильтром по типу и Id счета")
    @ApiResponse(responseCode = "200", description = "Список операций получен")
    public List<OperationResponse> getFilterOperations(@RequestParam("operationType") OperationType type
            , @RequestParam("accountId") Long accountId) {
        List<Operation> operationsList = accountService.getOperationWithFiler(type, accountId);
        return operationDTOMapper.mapToOperationListResponse(operationsList);
    }
}
