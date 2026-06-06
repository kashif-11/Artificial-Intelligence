package com.example.theskill_exchangenetwork;

import com.google.gson.annotations.SerializedName;

public class MatchModel {

    // SerializedName maps the exact JSON keys returning from your Python MongoDB API
    @SerializedName("name")
    private String name;

    @SerializedName("email")
    private String email; // Added to uniquely identify users for target messaging routing

    @SerializedName("skill_have")
    private String skillHave;

    @SerializedName("skill_want")
    private String skillWant;

    @SerializedName("match_score")
    private String matchPercentage;

    @SerializedName("contact")
    private String contact;

    // Default Constructor required by Retrofit/Gson for dynamic object instantiation
    public MatchModel() {
    }

    // Overloaded Constructor initialization setup block
    public MatchModel(String name, String email, String skillHave, String skillWant, String matchPercentage, String contact) {
        this.name = name;
        this.email = email;
        this.skillHave = skillHave;
        this.skillWant = skillWant;
        this.matchPercentage = matchPercentage;
        this.contact = contact;
    }

    // Fully professional Getter and Setter methods structure
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSkillHave() {
        return skillHave;
    }

    public void setSkillHave(String skillHave) {
        this.skillHave = skillHave;
    }

    public String getSkillWant() {
        return skillWant;
    }

    public void setSkillWant(String skillWant) {
        this.skillWant = skillWant;
    }

    public String getMatchPercentage() {
        return matchPercentage;
    }

    public void setMatchPercentage(String matchPercentage) {
        this.matchPercentage = matchPercentage;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }
}