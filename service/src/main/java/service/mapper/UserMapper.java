package service.mapper;

import entity.UserEntity;
import models.User;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class UserMapper {
    public User mapToDomain(UserEntity userEntity) {
        User user = new User(userEntity.getLogin(), userEntity.getName(), userEntity.getAge(), userEntity.getGender(),
                userEntity.getHairColor());
        user.setId(userEntity.getId());
        return user;
    }

    public UserEntity mapToEntity(User user) {
        UserEntity userEntity = new UserEntity(user.getLogin(), user.getLogin(), user.getAge(), user.getGender()
                , user.getHairColor());
        userEntity.setId(user.getId());
        return userEntity;
    }

    public User SetMapToDomain(Set<UserEntity> userEntities) {
        if (userEntities == null) return (User) Collections.emptySet();
        return (User) userEntities.stream().map(this::mapToDomain).collect(Collectors.toSet());
    }
}
