package entity;

import jakarta.persistence.*;
import models.Account;
import models.Gender;
import models.HairColor;

import java.util.*;

@Entity
@Table(name = "users")
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int age;

    @Column(unique = true, nullable = false)
    private String login;
    private String name;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Enumerated(EnumType.STRING)
    private HairColor hairColor;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AccountEntity> accounts = new ArrayList<>();

    @ManyToMany
    @JoinTable(
            name = "user_friends",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "friend_id")
    )
    private Set<UserEntity> friendsList = new HashSet<>();

    public UserEntity() {
    }

    public UserEntity(String login, String name, int age, Gender gender, HairColor hairColor) {
        this.login = login;
        this.age = age;
        this.name = name;
        this.gender = gender;
        this.hairColor = hairColor;
    }

    public Long getId() {
        return id;
    }

    public int getAge() {
        return age;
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

    public HairColor getHairColor() {
        return hairColor;
    }

    public Set<UserEntity> getFriendsList() {
        return friendsList != null ? friendsList : Collections.emptySet();
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void addFriend(UserEntity friend) {
        if (this.friendsList.add(friend)) {
            friend.addFriend(this);
        }
    }

    public void removeFriend(UserEntity friend) {
        if (this.friendsList.remove(friend)) {
            friend.removeFriend(this);
        }
    }

    public List<AccountEntity> getAccounts() {
        return Collections.unmodifiableList(accounts);
    }

    public void addAccount(AccountEntity account) {
        accounts.add(account);
        account.setUser(this);
    }

    public void removeAccount(Account account) {
        accounts.remove(account);
        account.setUser(null);
    }

}
