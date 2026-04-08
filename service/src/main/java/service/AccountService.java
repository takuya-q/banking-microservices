package service;

import dao.AccountRepository;
import dao.OperationRepository;
import dao.UserRepository;
import entity.AccountEntity;
import entity.OperationEntity;
import entity.UserEntity;
import models.Account;
import models.Operation;
import models.OperationType;
import models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import service.exceptions.EntityNotFoundException;
import service.exceptions.InsufficientFundsException;
import service.exceptions.InvalidAmountException;
import service.exceptions.SelfActionException;
import service.mapper.AccountMapper;
import service.mapper.OperationMapper;
import service.mapper.UserMapper;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class AccountService {
    @Autowired
    private AccountRepository accountRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private OperationRepository operationRepository;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private AccountMapper accountMapper;
    @Autowired
    private OperationMapper operationMapper;

    public AccountService(UserRepository userRepository, AccountRepository accountRepository, OperationRepository operationRepository) {
        this.accountRepository = accountRepository;
        this.userRepository = userRepository;
        this.operationRepository = operationRepository;
    }

    public Account createAccount(Long userId) {
        UserEntity userEntity = userRepository.findById(userId).orElseThrow
                (() -> new EntityNotFoundException("Пользователь с id " + userId + " не найден"));
        String accountNumber = UUID.randomUUID().toString();
        AccountEntity accountEntity = new AccountEntity(accountNumber, userEntity);
        accountRepository.save(accountEntity);
        return accountMapper.mapToDomain(accountEntity);
    }

    @Transactional(readOnly = true)
    public List<Account> getAccountByUserId(Long userId) {
        userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("Пользователь с id: " + userId + "не найден"));
        List<AccountEntity> accountEntities = accountRepository.findAllByUserId(userId);
        return accountEntities.stream().map(accountEntity -> accountMapper.mapToDomain(accountEntity))
                .collect(Collectors.toList());
    }

    public BigDecimal getBalance(String accountNumber) {
        return getAccountByNumber(accountNumber).getBalance();
    }

    @Transactional
    public void deposit(String accountNumber, BigDecimal amount) {
        validateAmount(amount);
        AccountEntity managedEntity = accountRepository.findByAccountNumber(accountNumber);
        if (managedEntity == null) {
            throw new EntityNotFoundException("Счет с номером " + accountNumber + " не найден");
        }
        Account account = accountMapper.mapToDomain(managedEntity);
        account.setBalance(account.getBalance().add(amount));
        account.addOperation(new Operation(amount, OperationType.DEPOSIT, account));
        accountMapper.updateEntityFromDomain(account, managedEntity);
    }

    @Transactional
    public void withdraw(Long initiatorUserId, String accountNumber, BigDecimal amount) {
        validateAmount(amount);
        AccountEntity managedEntity = accountRepository.findByAccountNumber(accountNumber);
        if (managedEntity == null) {
            throw new EntityNotFoundException("Счет с номером " + accountNumber + " не найден");
        }
        Account account = accountMapper.mapToDomain(managedEntity);
        checkOwnership(initiatorUserId, account);
        if (account.getBalance().compareTo(amount) < 0) {
            throw new InsufficientFundsException("Недостаточно средств на счете для снятия");
        }
        account.setBalance(account.getBalance().subtract(amount));
        account.addOperation(new Operation(amount, OperationType.WITHDRAWAL, account));
        accountMapper.updateEntityFromDomain(account, managedEntity);
    }

    @Transactional
    public void transfer(Long initiatorUserId, String fromAccountNumber, String toAccountNumber, BigDecimal amount) {
        validateAmount(amount);
        if (fromAccountNumber.equals(toAccountNumber)) {
            throw new SelfActionException("Нельзя перевести средства на тот же счет");
        }
        AccountEntity sourceAccountEntity = accountRepository.findByAccountNumber(fromAccountNumber);
        if (sourceAccountEntity == null) {
            throw new EntityNotFoundException("Счет с номером " + fromAccountNumber + " не найден");
        }
        checkOwnership(initiatorUserId, accountMapper.mapToDomain(sourceAccountEntity));
        AccountEntity targetAccountEntity = accountRepository.findByAccountNumber(toAccountNumber);
        if (targetAccountEntity == null) {
            throw new EntityNotFoundException("Счет с номером " + toAccountNumber + " не найден");
        }
        Account sourceAccount = accountMapper.mapToDomain(sourceAccountEntity);
        Account targetAccount = accountMapper.mapToDomain(targetAccountEntity);
        User sourceUser = sourceAccount.getUser();
        User targetUser = targetAccount.getUser();

        BigDecimal commissionRate = getCommissionRate(sourceUser, targetUser);
        BigDecimal commissionAmount = amount.multiply(commissionRate);
        BigDecimal totalDeduction = amount.add(commissionAmount);

        if (sourceAccount.getBalance().compareTo(totalDeduction) < 0) {
            throw new InsufficientFundsException("Недостаточно средств для перевода с учетом комисии");
        }

        sourceAccount.setBalance(sourceAccount.getBalance().subtract(totalDeduction));
        targetAccount.setBalance(targetAccount.getBalance().add(amount));

        sourceAccount.addOperation(new Operation(totalDeduction, OperationType.TRANSFER, sourceAccount));
        targetAccount.addOperation(new Operation(amount, OperationType.TRANSFER, targetAccount));

        accountMapper.updateEntityFromDomain(sourceAccount, sourceAccountEntity);
        accountMapper.updateEntityFromDomain(targetAccount, targetAccountEntity);
    }

    @Transactional(readOnly = true)
    public BigDecimal getBalance(Long initiatorId, String accountNumber) {
        Account account = getAccountByNumber(accountNumber);
        checkOwnership(initiatorId, account);
        return account.getBalance();
    }

    @Transactional(readOnly = true)
    public List<Operation> getHistory(Long initiatorId, String accountNumber) {
        Account account = getAccountByNumber(accountNumber);
        checkOwnership(initiatorId, account);
        return account.getHistory();
    }

    private void checkOwnership(Long userId, Account account) {
        if (!account.getUser().getId().equals(userId)) {
            throw new SecurityException("Вы можете управлять только своими счетами");
        }
    }

    private BigDecimal getCommissionRate(User sourceUser, User targetUser) {
        if (sourceUser.getId().equals(targetUser.getId())) {
            return BigDecimal.ZERO;
        }

        boolean isFriend = sourceUser.getFriendsList()
                .stream().anyMatch(friend -> friend.getId().equals(targetUser.getId()));

        if (isFriend) {
            return new BigDecimal("0.03");
        }
        return new BigDecimal("0.10");
    }

    @Transactional(readOnly = true)
    public Account getAccountByNumber(String accountNumber) {
        AccountEntity accountEntity = accountRepository.findByAccountNumber(accountNumber);
        if (accountEntity == null) {
            throw new EntityNotFoundException("Счет с номером " + accountNumber + " не найден");
        }
        return accountMapper.mapToDomain(accountEntity);
    }

    private void validateAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("Сумма операции должна быть больше нуля");
        }
    }

    @Transactional(readOnly = true)
    public List<Account> getAllAccounts() {
        List<AccountEntity> accountEntityList = accountRepository.findAll();
        return accountEntityList.stream().map(accountEntity -> accountMapper.mapToDomain(accountEntity))
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<Operation> getOperationWithFiler(OperationType operationType, Long accountId) {
        List<OperationEntity> operationEntityList = operationRepository.findAllByTypeAndAccountId(operationType, accountId);
        return operationMapper.mapEntityListToDomain(operationEntityList);
    }
}
