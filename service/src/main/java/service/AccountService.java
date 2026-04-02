package service;

import dao.AccountRepository;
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
import service.mapper.UserMapper;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class AccountService {
    @Autowired
    private AccountRepository accountRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private AccountMapper accountMapper;

    public AccountService(UserRepository userRepository, AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
        this.userRepository = userRepository;
    }

    public Account createAccount(Long userId) {
        UserEntity userEntity = userRepository.findById(userId).orElseThrow
                (() -> new EntityNotFoundException("Пользователь с id " + userId + " не найден"));
        String accountNumber = UUID.randomUUID().toString();
        AccountEntity accountEntity = new AccountEntity(accountNumber, userEntity);
        accountRepository.save(accountEntity);
        return accountMapper.mapToDomain(accountEntity);
    }

    public List<AccountEntity> getAccountByUserId(Long userId) {
        return accountRepository.findAllByUserId(userId);
    }

    public BigDecimal getBalance(String accountNumber) {
        return getAccountByNumber(accountNumber).getBalance();
    }

    @Transactional
    public void deposit(String accountNumber, BigDecimal amount) {
        validateAmount(amount);
        Account account = getAccountByNumber(accountNumber);
        account.setBalance(account.getBalance().add(amount));
        account.addOperation(new Operation(amount, OperationType.DEPOSIT, account));
        accountRepository.save(accountMapper.mapToEntity(account));
    }
    @Transactional
    public void withdraw(Long initiatorUserId, String accountNumber, BigDecimal amount) {
        validateAmount(amount);
        Account account = getAccountByNumber(accountNumber);
        checkOwnership(initiatorUserId, account);
        if (account.getBalance().compareTo(amount) < 0) {
            throw new InsufficientFundsException("Недостаточно средств на счете для снятия");
        }
        account.setBalance(account.getBalance().subtract(amount));
        account.addOperation(new Operation(amount, OperationType.WITHDRAWAL, account));
        accountRepository.save(accountMapper.mapToEntity(account));
    }

    @Transactional
    public void transfer(Long initiatorUserId, String fromAccountNumber, String toAccountNumber, BigDecimal amount) {
        validateAmount(amount);
        if (fromAccountNumber.equals(toAccountNumber)) {
            throw new SelfActionException("Нельзя перевести средства на тот же счет");
        }
        Account sourceAccount = getAccountByNumber(fromAccountNumber);
        checkOwnership(initiatorUserId, sourceAccount);
        Account targetAccount = getAccountByNumber(toAccountNumber);
        User sourceUser = userMapper.mapToDomain(userRepository.findById(sourceAccount.getUser().getId()).orElseThrow());
        User targetUser = userMapper.mapToDomain(userRepository.findById(targetAccount.getUser().getId()).orElseThrow());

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

        accountRepository.save(accountMapper.mapToEntity(sourceAccount));
        accountRepository.save(accountMapper.mapToEntity(targetAccount));
    }

    public BigDecimal getBalance(Long initiatorId, String accountNumber) {
        Account account = getAccountByNumber(accountNumber);
        checkOwnership(initiatorId, account);
        return account.getBalance();
    }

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

    public Account getAccountByNumber(String accountNumber) {
        AccountEntity accountEntity = accountRepository.findByAccountNumber(accountNumber).orElseThrow
                (() -> new EntityNotFoundException("Счет " + accountNumber + " не найден"));
        return accountMapper.mapToDomain(accountEntity);
    }

    private void validateAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("Сумма операции должна быть больше нуля");
        }
    }
}
