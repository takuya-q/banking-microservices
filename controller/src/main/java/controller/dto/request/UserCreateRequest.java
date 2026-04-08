package controller.dto.request;


import io.swagger.v3.oas.annotations.media.Schema;
import models.Gender;
import models.HairColor;

@Schema(description = "Запрос для создания пользователя")
public class UserCreateRequest {
    @Schema(description = "Возраст пользователя", example = "20")
    private int age;
    @Schema(description = "Логин пользователя", example = "john111")
    private String login;
    @Schema(description = "Имя пользователя", example = "John")
    private String name;
    @Schema(description = "Пол пользователя", example = "MALE")
    private Gender gender;
    @Schema(description = "Цвет волос пользователя", example = "BLACK")
    private HairColor hairColor;

    public UserCreateRequest() {
    }

    public UserCreateRequest(int age, String login, String name, Gender gender, HairColor hairColor) {
        this.age = age;
        this.login = login;
        this.name = name;
        this.gender = gender;
        this.hairColor = hairColor;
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
