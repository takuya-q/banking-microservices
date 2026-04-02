package controller.rest;

import controller.dto.request.UserCreateRequest;
import controller.dto.response.UserResponse;
import controller.mapper.UserDTOMapper;
import models.User;
import org.springframework.web.bind.annotation.*;
import service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;
    private final UserDTOMapper userDTOMapper;

    public UserController(UserService userService, UserDTOMapper userDTOMapper) {
        this.userService = userService;
        this.userDTOMapper = userDTOMapper;
    }

    @PostMapping
    public UserResponse create(@RequestBody UserCreateRequest userCreateRequest) {
        User user = userService.createUser(userCreateRequest.getLogin(), userCreateRequest.getName(),
                userCreateRequest.getAge(), userCreateRequest.getGender(), userCreateRequest.getHairColor());
        return userDTOMapper.mapToResponse(user);
    }

    @GetMapping("/{userId}")
    public UserResponse getUserById(@PathVariable("userId") Long userId) {
        User user = userService.getUserById(userId);
        return userDTOMapper.mapToResponse(user);
    }

    @PutMapping("/{userId}/friends/{friendId}")
    public UserResponse addFriend(@PathVariable("userId") Long userId, @PathVariable("friendId") Long friendId) {
        User user = userService.getUserById(userId);
        user.addFriend(userService.getUserById(friendId));
        return userDTOMapper.mapToResponse(user);
    }

    @DeleteMapping("/{userId}/friends/{friendId}")
    public UserResponse removeFriend(@PathVariable("userId") Long userId, @PathVariable("friendId") Long friendId) {
        User user = userService.getUserById(userId);
        user.removeFriend(userService.getUserById(friendId));
        return userDTOMapper.mapToResponse(user);
    }
}
