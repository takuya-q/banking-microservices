package controller.dto.response;

import models.Gender;
import models.HairColor;

public class UserResponse {
    private Long id;
    private int age;
    private String login;
    private String name;
    private Gender gender;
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
