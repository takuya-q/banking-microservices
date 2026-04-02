package dao;

import entity.UserEntity;
import models.Gender;
import models.HairColor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {
    Set<UserEntity> findAllByGenderAndHairColor(Gender gender, HairColor hairColor);

    Set<UserEntity> findAllByFriendsListId(Long id);
}
