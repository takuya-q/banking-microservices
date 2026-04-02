package service;

import dao.UserRepository;
import entity.UserEntity;
import models.Gender;
import models.HairColor;
import models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import service.exceptions.EntityNotFoundException;
import service.exceptions.SelfActionException;
import service.mapper.UserMapper;

import java.util.Set;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserMapper userMapper;


    public User createUser(String login, String name, int age, Gender gender, HairColor hairColor) {
        UserEntity userEntity = new UserEntity(login, name, age, gender, hairColor);
        userRepository.save(userEntity);
        return userMapper.mapToDomain(userEntity);
    }

    public User getUserById(Long id) {
        UserEntity userEntity = userRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException("Пользователя с id: " + id + " не найден"));
        return userMapper.mapToDomain(userEntity);
    }

    @Transactional
    public void addFriend(Long userId, Long friendId) {
        if (userId.equals(friendId)) {
            throw new SelfActionException("Пользователь не может добавить себя в друзья");
        }
        UserEntity userEntity = userRepository.findById(userId).orElseThrow
                (() -> new EntityNotFoundException("Пользователь с id: " + userId + " не найден"));
        UserEntity friend = userRepository.findById(friendId).orElseThrow
                ((() -> new EntityNotFoundException("Пользователь с id: " + friendId + " не найден")));
        userEntity.addFriend(friend);
        userRepository.save(userEntity);
    }

    @Transactional
    public void removeFriend(Long userId, Long friendId) {
        UserEntity userEntity = userRepository.findById(userId).orElseThrow
                ((() -> new EntityNotFoundException("Пользователь с id: " + userId + " не найден")));
        UserEntity friend = userRepository.findById(friendId).orElseThrow
                ((() -> new EntityNotFoundException("Пользователь с id: " + userId + " не найден")));
        userEntity.removeFriend(friend);
        userRepository.save(userEntity);
    }

    public Set<User> findAllFriends(Long userId) {
        return userMapper.SetMapToDomain(userRepository.findAllByFriendsListId(userId)).getFriendsList();
    }
}
