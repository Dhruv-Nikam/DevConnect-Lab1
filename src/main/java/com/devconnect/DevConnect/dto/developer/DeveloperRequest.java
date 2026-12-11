package com.devconnect.DevConnect.dto.developer;

import com.devconnect.DevConnect.model.Developer;

import java.util.ArrayList;
import java.util.List;

public class DeveloperRequest {
    private String name;
    private String email;
    private String phoneNumber;
    private String bio;
    private List<String> skills;
    private String linkedInURL;
    private String gitHubURL;

    public DeveloperRequest() {}

    public Developer toEntity() {
        Developer developer = new Developer();
        developer.setName(name);
        developer.setEmail(email);
        developer.setPhoneNumber(phoneNumber);
        developer.setBio(bio);
        developer.setSkills(skills);
        developer.setLinkedInURL(linkedInURL);
        developer.setGitHubURL(gitHubURL);
        return developer;
    }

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

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills == null ? new ArrayList<>() : new ArrayList<>(skills);
    }

    public String getLinkedInURL() {
        return linkedInURL;
    }

    public void setLinkedInURL(String linkedInURL) {
        this.linkedInURL = linkedInURL;
    }

    public String getGitHubURL() {
        return gitHubURL;
    }

    public void setGitHubURL(String gitHubURL) {
        this.gitHubURL = gitHubURL;
    }
}
