package controller.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import models.Gender;
import models.HairColor;

@Schema(description = "Ответ для получения полного объекта пользователя")
public class UserResponse {
    @Schema(description = "Уникальный Id пользователя", example = "3")
    private Long id;
    @Schema(description = "Возраст пользователя", example = "80")
    private int age;
    @Schema(description = "Логин пользователя", example = "ivanLimar")
    private String login;
    @Schema(description = "Имя пользователя", example = "Ivan")
    private String name;
    @Schema(description = "Пол пользователя", example = "FEMALE")
    private Gender gender;
    @Schema(description = "Цвет волос пользователя", example = "OTHER")
    private HairColor hairColor;

    public UserResponse() {
    }

    public UserResponse(Long id, String login, String name, int age, Gender gender, HairColor hairColor) {
        this.id = id;
        this.age = age;
        this.login = login;
        this.name = name;
        this.gender = gender;
        this.hairColor = hairColor;
    }

    public Long getId() {
        return id;
    }

    public int getAge() {
        return age;
    }

    public String getLogin() {
        return login;
    }

    public String getName() {
        return name;
    }

    public Gender getGender() {
        return gender;
    }

    public HairColor getHairColor() {
        return hairColor;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public void setHairColor(HairColor hairColor) {
        this.hairColor = hairColor;
    }
}
