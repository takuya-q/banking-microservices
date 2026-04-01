package dao;

import entity.UserEntity;
import models.Gender;
import models.HairColor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Set;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    Object save(UserEntity userEntity);

    Set<UserEntity> findAllByGenderAndColor(Gender gender, HairColor hairColor);

    Set<UserEntity> findAllByFriendsUserId(Long id);
}
