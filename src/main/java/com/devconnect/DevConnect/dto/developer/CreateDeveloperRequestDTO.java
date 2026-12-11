package com.devconnect.DevConnect.dto.developer;

import com.devconnect.DevConnect.model.Developer;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

public class CreateDeveloperRequestDTO {
    @NotBlank(message = "Name is required and must not be blank")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;

    @NotBlank(message = "Email is required and must not be blank")
    @Email(message = "Email must be a valid email address")
    @Size(max = 255, message = "Email must not exceed 255 characters")
    private String email;

    @NotBlank(message = "Phone number is required")
    @Pattern(
            regexp = "^[+]?[0-9][0-9 ()-]{5,18}[0-9]$",
            message = "Phone number must be between 7 and 20 characters and contain a valid phone format")
    private String phoneNumber;

    @NotBlank(message = "Bio is required")
    @Size(min = 10, max = 500, message = "Bio must be between 10 and 500 characters")
    private String bio;

    @Pattern(
            regexp = "^$|^https?://[^\\s]+$",
            message = "GitHub URL must be a valid HTTP or HTTPS URL")
    @Size(max = 2048, message = "GitHub URL must not exceed 2048 characters")
    private String gitHubUrl;

    @Pattern(
            regexp = "^$|^https?://[^\\s]+$",
            message = "LinkedIn URL must be a valid HTTP or HTTPS URL")
    @Size(max = 2048, message = "LinkedIn URL must not exceed 2048 characters")
    private String linkedInUrl;

    @Size(max = 50, message = "A developer can have at most 50 skills")
    private List<@NotBlank(message = "Skill names must not be blank")
            @Size(min = 1, max = 50, message = "Skill names must be between 1 and 50 characters") String> skills;

    public CreateDeveloperRequestDTO() {}

    public Developer toEntity() {
        Developer developer = new Developer();
        developer.setName(name);
        developer.setEmail(email);
        developer.setPhoneNumber(phoneNumber);
        developer.setBio(bio);
        developer.setGitHubURL(gitHubUrl);
        developer.setLinkedInURL(linkedInUrl);
        developer.setSkills(skills);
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

    public String getGitHubUrl() {
        return gitHubUrl;
    }

    public void setGitHubUrl(String gitHubUrl) {
        this.gitHubUrl = gitHubUrl;
    }

    public String getLinkedInUrl() {
        return linkedInUrl;
    }

    public void setLinkedInUrl(String linkedInUrl) {
        this.linkedInUrl = linkedInUrl;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills == null ? new ArrayList<>() : new ArrayList<>(skills);
    }
}
