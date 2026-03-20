package dao;

import models.User;

import java.util.Optional;

public interface UserDao {
    void save(User user);

    void update(User user);

    Optional<User> findById(Long id);
}
