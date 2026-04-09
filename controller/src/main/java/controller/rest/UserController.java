package controller.rest;

import controller.dto.request.UserCreateRequest;
import controller.dto.response.UserResponse;
import controller.dto.response.UserResponseFriendsList;
import controller.mapper.UserDTOMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import models.Gender;
import models.HairColor;
import models.User;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;
import service.UserService;

import java.util.List;
import java.util.Set;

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
    @Operation(summary = "Создание пользователя")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Пользователь успешно создан"),
    @ApiResponse(responseCode = "409", description = "Пользователь с таким логином уже существует", content = @Content)})
    public UserResponse create(@RequestBody UserCreateRequest userCreateRequest) {
        User user = userService.createUser(userCreateRequest.getLogin(), userCreateRequest.getName(),
                userCreateRequest.getAge(), userCreateRequest.getGender(), userCreateRequest.getHairColor());
        return userDTOMapper.mapToResponse(user);
    }

    @GetMapping("/{userId}")
    @Operation(summary = "Получить пользователя по идентификатору")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Пользователь найден")
            , @ApiResponse(responseCode = "404", description = "Пользователь не найден в базе", content = @Content)})
    public UserResponse getUserById(@PathVariable("userId") Long userId) {
        User user = userService.getUserById(userId);
        return userDTOMapper.mapToResponse(user);
    }

    @PutMapping("/{userId}/friends/{friendId}")
    @Operation(summary = "Добавить пользователя в друзья по id")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Пользователь добавлен в друзья")
            , @ApiResponse(responseCode = "404", description = "Один из пользователей не найден", content = @Content)
            , @ApiResponse(responseCode = "400", description = "Попытка добавить самого себя в друзья", content = @Content)})
    public UserResponseFriendsList addFriend(@PathVariable("userId") Long userId, @PathVariable("friendId") Long friendId) {
        userService.addFriend(userId, friendId);
        Set<User> friends = userService.findAllFriends(userId);
        return userDTOMapper.mapFriendsListToUserResponse(friends);
    }

    @DeleteMapping("/{userId}/friends/{friendId}")
    @Operation(summary = "Удалить пользоваеля из друзей по id")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Пользователь удален из друзей")
            , @ApiResponse(responseCode = "404", description = "Один из пользователей не найден", content = @Content)})
    public UserResponseFriendsList removeFriend(@PathVariable("userId") Long userId, @PathVariable("friendId") Long friendId) {
        userService.removeFriend(userId, friendId);
        Set<User> friends = userService.findAllFriends(userId);
        return userDTOMapper.mapFriendsListToUserResponse(friends);
    }

    @GetMapping("/{userId}/friends")
    @Operation(summary = "Все друзья пользователя")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Список друзей получен")
            , @ApiResponse(responseCode = "404", description = "Пользователь не найден", content = @Content)})
    public UserResponseFriendsList findAllFriends(@PathVariable("userId") Long userId) {
        Set<User> friends = userService.findAllFriends(userId);
        return userDTOMapper.mapFriendsListToUserResponse(friends);
    }

    @GetMapping("/filter")
    @Operation(summary = "Все пользователи с фильтром по гендеру и цвету волос")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Список пользователей получен")})
    public Set<UserResponse> getUserByFilter(@RequestParam("gender") Gender gender, @RequestParam("hairColor") HairColor hairColor) {
        Set<User> userSet = userService.findAllUsersWithFilter(gender, hairColor);
        return userDTOMapper.mapToSetResponse(userSet);
    }
}
