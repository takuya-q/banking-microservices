package controller.mapper;

import controller.dto.response.UserResponse;
import controller.dto.response.UserResponseFriendsList;
import models.User;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.stream.Collectors;

@Component
public class UserDTOMapper {
    public UserResponse mapToResponse(User user) {
        return new UserResponse(user.getId(), user.getLogin(), user.getName(), user.getAge(),
                user.getGender(), user.getHairColor());
    }

    public UserResponseFriendsList mapFriendsListToUserResponse(Set<User> friendsList) {
        Set<UserResponse> friendsSet = friendsList.stream().map(this::mapToResponse).collect(Collectors.toSet());
        return new UserResponseFriendsList(friendsSet);
    }

    public Set<UserResponse> mapToSetResponse(Set<User> userSet) {
        return userSet.stream().map(this::mapToResponse).collect(Collectors.toSet());
    }
}
