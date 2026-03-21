package dao;

import models.User;

import java.util.Optional;
import java.util.Set;

public interface UserDao {
    void save(User user);

    void update(User user);

    Optional<User> findById(Long id);

    Set<User> findFriendsByUserId(Long userId);
}
