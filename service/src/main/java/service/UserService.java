package service;

import dao.UserDao;
import models.Gender;
import models.HairColor;
import models.User;
import service.exceptions.EntityNotFoundException;
import service.exceptions.SelfActionException;

import java.util.Set;

public class UserService {
    private final UserDao userDao;

    public UserService(UserDao userDao) {
        this.userDao = userDao;
    }

    public User createUser(String login, String name, int age, Gender gender, HairColor hairColor) {
        User user = new User(login, name, age, gender, hairColor);
        userDao.save(user);
        return user;
    }

    public User getUserById(Long id) {
        return userDao.findById(id).orElseThrow(() -> new EntityNotFoundException("Пользователь с id " + id + " не найден"));
    }

    public void addFriend(Long userId, Long friendId) {
        if (userId.equals(friendId)) {
            throw new SelfActionException("Пользователь не может добавить себя в друзья");
        }
        User user = getUserById(userId);
        User friend = getUserById(friendId);
        user.addFriend(friend);
        userDao.update(user);
    }

    public void removeFriend(Long userId, Long friendId) {
        User user = getUserById(userId);
        User friend = getUserById(friendId);
        user.removeFriend(friend);
        userDao.update(user);
    }

    public Set<User> getFriends(Long userId) {
        return userDao.findFriendsByUserId(userId);
    }
}
