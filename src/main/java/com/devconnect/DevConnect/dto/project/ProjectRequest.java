package com.devconnect.DevConnect.dto.project;

import com.devconnect.DevConnect.model.Project;

import java.util.ArrayList;
import java.util.List;

public class ProjectRequest {
    private String projectTitle;
    private String description;
    private List<String> skills;
    private Long ownerId;
    private String githubUrl;
    private List<Long> members;

    public ProjectRequest() {}

    public Project toEntity() {
        Project project = new Project();
        project.setProjectTitle(projectTitle);
        project.setDescription(description);
        project.setSkills(skills);
        project.setOwnerId(ownerId);
        project.setGithubUrl(githubUrl);
        project.setMembers(members);
        return project;
    }

    public String getProjectTitle() {
        return projectTitle;
    }

    public void setProjectTitle(String projectTitle) {
        this.projectTitle = projectTitle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills == null ? new ArrayList<>() : new ArrayList<>(skills);
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
    }

    public String getGithubUrl() {
        return githubUrl;
    }

    public void setGithubUrl(String githubUrl) {
        this.githubUrl = githubUrl;
    }

    public List<Long> getMembers() {
        return members;
    }

    public void setMembers(List<Long> members) {
        this.members = members == null ? new ArrayList<>() : new ArrayList<>(members);
    }
}
