package controller.mapper;

import controller.dto.response.UserResponse;
import models.User;
import org.springframework.stereotype.Component;

@Component
public class UserDTOMapper {
    public UserResponse mapToResponse(User user){
        return new UserResponse(user.getId(), user.getLogin(), user.getName(), user.getAge(),
                user.getGender(), user.getHairColor());
    }
}
