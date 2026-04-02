package controller.dto.request;


import models.Gender;
import models.HairColor;

public class UserCreateRequest {
    private int age;
    private String login;
    private String name;
    private Gender gender;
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
