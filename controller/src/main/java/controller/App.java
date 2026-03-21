package controller;

import dao.AccountDao;
import dao.UserDao;
import dao.UserDaoImpl;
import dao.AccountDaoImpl;
import models.*;
import service.AccountService;
import service.UserService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class App {
    public static void main(String[] args) {
        UserDao userDao = new UserDaoImpl();
        AccountDao accountDao = new AccountDaoImpl();

        UserService userService = new UserService(userDao);
        AccountService accountService = new AccountService(userDao, accountDao);

        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\n1. Войти по ID");
            System.out.println("2. Зарегистрироваться");
            System.out.println("0. Выход");
            System.out.println("> ");

            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1" -> {
                        System.out.print("Введите ваш ID: ");
                        Long userId = Long.parseLong(scanner.nextLine());
                        User currentUser = userService.getUserById(userId);
                        userMenu(scanner, currentUser, userService, accountService);
                    }
                    case "2" -> {
                        System.out.print("Логин: ");
                        String login = scanner.nextLine();
                        System.out.print("Имя: ");
                        String name = scanner.nextLine();
                        System.out.print("Возраст: ");
                        int age = Integer.parseInt(scanner.nextLine());

                        System.out.print("Пол (MALE/FEMALE): ");
                        Gender gender = Gender.valueOf(scanner.nextLine().toUpperCase());

                        System.out.print("Цвет волос (BLONDE, BRUNETTE, RED, BLACK, OTHER): ");
                        HairColor hairColor = HairColor.valueOf(scanner.nextLine().toUpperCase());

                        User newUser = userService.createUser(login, name, age, gender, hairColor);
                        System.out.println("Регистрация успешна. Ваш id для входа: " + newUser.getId());
                    }
                    case "0" -> isRunning = false;
                    default -> System.out.println("Неверная команда");
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
        scanner.close();
    }

    private static void userMenu(Scanner scanner, User user, UserService userService, AccountService accountService) {
        boolean loggedIn = true;
        while (loggedIn) {
            System.out.println("\nПрофиль: " + user.getName() + " | id: " + user.getId());
            System.out.println("1. Открыть новый счет");
            System.out.println("2. Мои счета");
            System.out.println("3. Баланс счета");
            System.out.println("4. Пополнить счет");
            System.out.println("5. Снять средства");
            System.out.println("6. Перевод по номеру счета");
            System.out.println("7. Добавить друга по id");
            System.out.println("8. Список друзей");
            System.out.println("9. История операций счета");
            System.out.println("0. Выйти из аккаунта");
            System.out.print("> ");

            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        Account newAccount = accountService.createAccount(user.getId());
                        System.out.println("Счет открыт. Номер счета: " + newAccount.getAccountNumber());
                        break;
                    case "2":
                        List<Account> accounts = accountService.getAccountByUserId(user.getId());
                        if (accounts.isEmpty()) {
                            System.out.println("У вас нет открытых счетов");
                        } else {
                            System.out.println("Ваши счета: ");
                            for (Account acc : accounts) {
                                System.out.println(acc.getAccountNumber());
                            }
                        }
                        break;
                    case "3":
                        System.out.println("Введите номер вашего счета: ");
                        String checkAccount = scanner.nextLine();
                        boolean found = false;
                        for (Account acc : accountService.getAccountByUserId(user.getId())) {
                            if (acc.getAccountNumber().equals(checkAccount)) {
                                System.out.println("Баланс счета: " + checkAccount + ": " + acc.getBalance());
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            System.out.println("Счет не найден или не принадлежит вам");
                        }
                        break;
                    case "4":
                        System.out.print("Номер счета для пополнения: ");
                        String depositAcc = scanner.nextLine();
                        System.out.print("Сумма пополнения: ");
                        BigDecimal depositAmount = new BigDecimal(scanner.nextLine());
                        accountService.deposit(depositAcc, depositAmount);
                        System.out.println("Счет пополнен");
                        break;
                    case "5":
                        System.out.print("Номер вашего счета для снятия: ");
                        String withAccount = scanner.nextLine();
                        System.out.print("Сумма снятия: ");
                        BigDecimal withAmount = new BigDecimal(scanner.nextLine());
                        accountService.withdraw(user.getId(), withAccount, withAmount);
                        System.out.println("Средства сняты");
                        break;
                    case "6":
                        System.out.print("Номер вашего счета: ");
                        String fromAccount = scanner.nextLine();
                        System.out.print("Номер счета получателя: ");
                        String toAccount = scanner.nextLine();
                        System.out.print("Сумма перевода: ");
                        BigDecimal transferAmount = new BigDecimal(scanner.nextLine());
                        accountService.transfer(user.getId(), fromAccount, toAccount, transferAmount);
                        System.out.println("Перевод выполнен");
                        break;
                    case "7":
                        System.out.print("id пользователя для добавления в друзья: ");
                        Long friendId = Long.parseLong(scanner.nextLine());
                        userService.addFriend(user.getId(), friendId);
                        System.out.println("Пользователь добавлен в друзья");
                        break;
                    case "8":
                        Set<User> friends = userService.getFriends(user.getId());
                        if (friends.isEmpty()) {
                            System.out.println("У вас нет друзей в списке");
                        } else {
                            System.out.println("Вашт друзья: ");
                            for (User friend : friends) {
                                System.out.println("id: " + friend.getId() + " | Имя: " + friend.getName());
                            }
                        }
                        break;
                    case "9":
                        System.out.print("Введите номер вашего счета: ");
                        String historyAccount = scanner.nextLine();
                        List<Operation> history = accountService.getHistory(user.getId(), historyAccount);
                        if (history.isEmpty()) {
                            System.out.println("История операции пуста");
                        } else {
                            System.out.println("История операций по счету " + historyAccount + " : ");
                            for (Operation op : history) {
                                System.out.println(op.getTimestamp() + " " + op.getType() + " Сумма: " + op.getAmount());
                            }
                        }
                        break;
                    case "0":
                        loggedIn = false;
                        break;
                    default:
                        System.out.println("Неверная команда");
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
