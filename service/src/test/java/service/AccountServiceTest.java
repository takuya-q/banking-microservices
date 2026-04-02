//package service;
//
//import models.Account;
//import models.OperationType;
//import models.User;
//import org.junit.jupiter.api.Disabled;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//import service.exceptions.InsufficientFundsException;
//
//import java.math.BigDecimal;
//import java.util.Collections;
//import java.util.Optional;
//import java.util.Set;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.mockito.Mockito.*;
//
//@Disabled()
//@ExtendWith(MockitoExtension.class)
//public class AccountServiceTest {
//    @Mock
//    private AccountDao accountDao;
//    @Mock
//    private UserDao userDao;
//    @InjectMocks
//    private AccountService accountService;
//
//    @Test
//    void withdraw_WithSufficientFunds_ShouldDecreaseBalanceAndSaveHistory() {
//        Long userId = 1L;
//        String accountNumber = "12345";
//        BigDecimal initialBalance = new BigDecimal("1000.00");
//        BigDecimal withdrawAmount = new BigDecimal("200.00");
//
//        User mockUser = mock(User.class);
//        when(mockUser.getId()).thenReturn(userId);
//
//        Account account = new Account(accountNumber, mockUser);
//        account.setBalance(initialBalance);
//
//        when(accountDao.findByAccountNumber(accountNumber)).thenReturn(Optional.of(account));
//        accountService.withdraw(userId, accountNumber, withdrawAmount);
//
//        assertEquals(new BigDecimal("800.00"), account.getBalance());
//        assertEquals(1, account.getHistory().size());
//        assertEquals(OperationType.WITHDRAWAL, account.getHistory().getFirst().getType());
//        assertEquals(withdrawAmount, account.getHistory().getFirst().getAmount());
//
//        verify(accountDao, times(1)).update(account);
//    }
//
//    @Test
//    void withdraw_WithInsufficientFunds_ShouldThrowException() {
//        Long userId = 1L;
//        String accountNumber = "12345";
//        BigDecimal initialBalance = new BigDecimal("100.00");
//        BigDecimal withdrawAmount = new BigDecimal("500.00");
//
//        User mockUser = mock(User.class);
//        when(mockUser.getId()).thenReturn(userId);
//
//        Account account = new Account(accountNumber, mockUser);
//        account.setBalance(initialBalance);
//
//        when(accountDao.findByAccountNumber(accountNumber)).thenReturn(Optional.of(account));
//
//        assertThrows(InsufficientFundsException.class, () ->
//        {
//            accountService.withdraw(userId, accountNumber, withdrawAmount);
//        });
//        assertEquals(new BigDecimal("100.00"), account.getBalance());
//        verify(accountDao, never()).update(any(Account.class));
//    }
//
//    @Test
//    void deposit_ShouldIncreaseBalanceAndSaveHistory() {
//        String accountNumber = "12345";
//        BigDecimal initialBalance = new BigDecimal("100.00");
//        BigDecimal depositAmount = new BigDecimal("50.00");
//
//        User mockUser = mock(User.class);
//        Account account = new Account(accountNumber, mockUser);
//        account.setBalance(initialBalance);
//
//        when(accountDao.findByAccountNumber(accountNumber)).thenReturn(Optional.of(account));
//
//        accountService.deposit(accountNumber, depositAmount);
//        assertEquals(new BigDecimal("150.00"), account.getBalance());
//
//        assertEquals(1, account.getHistory().size());
//        assertEquals(OperationType.DEPOSIT, account.getHistory().getFirst().getType());
//        assertEquals(depositAmount, account.getHistory().getFirst().getAmount());
//
//        verify(accountDao, times(1)).update(account);
//    }
//
//    @Test
//    void transfer_ToOwnAccount_ShouldApplyZeroCommissionAndSaveHistory() {
//        Long userId = 1L;
//        String fromAccountNumber = "111";
//        String toAccountNumber = "222";
//        BigDecimal transferAmount = new BigDecimal("100.00");
//
//        User user = mock(User.class);
//        when(user.getId()).thenReturn(userId);
//
//        Account sourceAccount = new Account(fromAccountNumber, user);
//        sourceAccount.setBalance(new BigDecimal("500.00"));
//
//        Account targetAccount = new Account(toAccountNumber, user);
//        targetAccount.setBalance(new BigDecimal("100.00"));
//
//        when(accountDao.findByAccountNumber(fromAccountNumber)).thenReturn(Optional.of(sourceAccount));
//        when(accountDao.findByAccountNumber(toAccountNumber)).thenReturn(Optional.of(targetAccount));
//        when(userDao.findById(userId)).thenReturn(Optional.of(user));
//
//        accountService.transfer(userId, fromAccountNumber, toAccountNumber, transferAmount);
//
//        assertEquals(new BigDecimal("400.00"), sourceAccount.getBalance());
//        assertEquals(new BigDecimal("200.00"), targetAccount.getBalance());
//
//        assertEquals(1, sourceAccount.getHistory().size());
//        assertEquals(OperationType.TRANSFER, sourceAccount.getHistory().getFirst().getType());
//        assertEquals(new BigDecimal("100.00"), sourceAccount.getHistory().getFirst().getAmount());
//
//        assertEquals(1, targetAccount.getHistory().size());
//        assertEquals(OperationType.TRANSFER, targetAccount.getHistory().getFirst().getType());
//        assertEquals(new BigDecimal("100.00"), targetAccount.getHistory().getFirst().getAmount());
//
//        verify(accountDao).update(sourceAccount);
//        verify(accountDao).update(targetAccount);
//    }
//
//    @Test
//    void transfer_ToFriend_ShouldApplyThreePercentCommissionAndSaveHistory() {
//        Long sourceUserId = 1L;
//        Long targetUserId = 2L;
//        String fromAccountNumber = "111";
//        String toAccountNumber = "222";
//        BigDecimal transferAmount = new BigDecimal("100.00");
//
//        User sourceUser = mock(User.class);
//        User targetUser = mock(User.class);
//
//        when(sourceUser.getId()).thenReturn(sourceUserId);
//        when(targetUser.getId()).thenReturn(targetUserId);
//        when(userDao.findById(sourceUserId)).thenReturn(Optional.of(sourceUser));
//        when(userDao.findById(targetUserId)).thenReturn(Optional.of(targetUser));
//        when(sourceUser.getFriendsList()).thenReturn(Set.of(targetUser));
//
//        Account sourceAccount = new Account(fromAccountNumber, sourceUser);
//        sourceAccount.setBalance(new BigDecimal("500.00"));
//
//        Account targetAccount = new Account(toAccountNumber, targetUser);
//        targetAccount.setBalance(new BigDecimal("100.00"));
//
//        when(accountDao.findByAccountNumber(fromAccountNumber)).thenReturn(Optional.of(sourceAccount));
//        when(accountDao.findByAccountNumber(toAccountNumber)).thenReturn(Optional.of(targetAccount));
//
//        accountService.transfer(sourceUserId, fromAccountNumber, toAccountNumber, transferAmount);
//
//        assertEquals(new BigDecimal("397.0000"), sourceAccount.getBalance());
//        assertEquals(new BigDecimal("200.00"), targetAccount.getBalance());
//
//        assertEquals(1, sourceAccount.getHistory().size());
//        assertEquals(OperationType.TRANSFER, sourceAccount.getHistory().getFirst().getType());
//        assertEquals(new BigDecimal("103.0000"), sourceAccount.getHistory().getFirst().getAmount());
//
//        assertEquals(1, targetAccount.getHistory().size());
//        assertEquals(OperationType.TRANSFER, targetAccount.getHistory().getFirst().getType());
//        assertEquals(new BigDecimal("100.00"), targetAccount.getHistory().getFirst().getAmount());
//    }
//
//    @Test
//    void transfer_ToStranger_ShouldApplyTenPercentCommissionAndSaveHostory() {
//        Long sourceUserId = 1L;
//        Long targetUserId = 2L;
//        String fromAccountNumber = "111";
//        String toAccountNumber = "222";
//        BigDecimal transferAmount = new BigDecimal("100.00");
//
//        User sourceUser = mock(User.class);
//        User targetUser = mock(User.class);
//
//        when(sourceUser.getId()).thenReturn(sourceUserId);
//        when(targetUser.getId()).thenReturn(targetUserId);
//        when(sourceUser.getFriendsList()).thenReturn(Collections.emptySet());
//
//        when(userDao.findById(sourceUserId)).thenReturn(Optional.of(sourceUser));
//        when(userDao.findById(targetUserId)).thenReturn(Optional.of(targetUser));
//
//        Account sourceAccount = new Account(fromAccountNumber, sourceUser);
//        sourceAccount.setBalance(new BigDecimal("500.00"));
//
//        Account targetAccount = new Account(toAccountNumber, targetUser);
//        targetAccount.setBalance(new BigDecimal("100.00"));
//
//        when(accountDao.findByAccountNumber(fromAccountNumber)).thenReturn(Optional.of(sourceAccount));
//        when(accountDao.findByAccountNumber(toAccountNumber)).thenReturn(Optional.of(targetAccount));
//
//        accountService.transfer(sourceUserId, fromAccountNumber, toAccountNumber, transferAmount);
//
//        assertEquals(new BigDecimal("390.0000"), sourceAccount.getBalance());
//        assertEquals(new BigDecimal("200.00"), targetAccount.getBalance());
//
//        assertEquals(1, sourceAccount.getHistory().size());
//        assertEquals(OperationType.TRANSFER, sourceAccount.getHistory().getFirst().getType());
//        assertEquals(new BigDecimal("110.0000"), sourceAccount.getHistory().getFirst().getAmount());
//
//        assertEquals(1, targetAccount.getHistory().size());
//        assertEquals(OperationType.TRANSFER, targetAccount.getHistory().getFirst().getType());
//        assertEquals(new BigDecimal("100.00"), targetAccount.getHistory().getFirst().getAmount());
//    }
//}