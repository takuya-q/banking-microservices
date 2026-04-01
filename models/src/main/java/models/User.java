package models;

import java.util.*;

public class User {
    private Long id;
    private int age;

    private String login;
    private String name;

    private Gender gender;

    private HairColor hairColor;

    private List<Account> accounts = new ArrayList<>();

    private Set<User> friendsList = new HashSet<>();

    public User() {
    }

    public User(String login, String name, int age, Gender gender, HairColor hairColor) {
        this.login = login;
        this.age = age;
        this.name = name;
        this.gender = gender;
        this.hairColor = hairColor;
    }

    public Long getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    public String getName() {
        return name;
    }

    public Gender getGender() {
        return gender;
    }

    public int getAge() {
        return age;
    }

    public HairColor getHairColor() {
        return hairColor;
    }

    public Set<User> getFriendsList() {
        return Collections.unmodifiableSet(friendsList);
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void addFriend(User friend) {
        if (this.friendsList.add(friend)) {
            friend.addFriend(this);
        }
    }

    public void removeFriend(User friend) {
        if (this.friendsList.remove(friend)) {
            friend.removeFriend(this);
        }
    }

    public List<Account> getAccounts() {
        return Collections.unmodifiableList(accounts);
    }

    public void addAccount(Account account) {
        accounts.add(account);
        account.setUser(this);
    }

    public void removeAccount(Account account) {
        accounts.remove(account);
        account.setUser(null);
    }
}