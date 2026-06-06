package com.example.theskill_exchangenetwork;

public class LoginResponse {
    private String status;
    private String message;
    private String user_name;
    private String user_email;
    private String user_skill_have;
    private String user_skill_want;

    public String getUserName() { return user_name; }
    public String getUserEmail() { return user_email; }
    public String getUserSkillHave() { return user_skill_have; }
    public String getUserSkillWant() { return user_skill_want; }
}