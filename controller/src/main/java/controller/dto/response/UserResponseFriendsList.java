package controller.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.Set;

@Schema(description = "Ответ для получения списка друзей пользователя")
public class UserResponseFriendsList {
    @Schema(description = "Список друзей")
    private Set<UserResponse> friendList;

    public UserResponseFriendsList() {
    }

    public UserResponseFriendsList(Set<UserResponse> friendList) {
        this.friendList = friendList;
    }

    public Set<UserResponse> getFriendList() {
        return friendList;
    }

    public void setFriendList(Set<UserResponse> friendList) {
        this.friendList = friendList;
    }
}
