package com.devconnect.DevConnect.controller;

import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.service.ProjectService;
import com.devconnect.DevConnect.dto.project.ProjectRequest;
import com.devconnect.DevConnect.dto.project.ProjectResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }


    @GetMapping
    public ResponseEntity<List<ProjectResponse>> getAllProjects() {

        List<Project> projects = projectService.getAllProjects();

        if(projects == null || projects.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(projects.stream()
                .map(ProjectResponse::fromEntity)
                .toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponse> getProjectById(@PathVariable Long id) {
        Project project = projectService.getProjectById(id);

        if(project == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(ProjectResponse.fromEntity(project));
    }

    @GetMapping("/search")
    public ResponseEntity<List<ProjectResponse>> getProjectsBySkill(@RequestParam String skill) {
        List<Project> projects = projectService.getProjectsBySkill(skill);

        if(projects == null || projects.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(projects.stream()
                .map(ProjectResponse::fromEntity)
                .toList());
    }

    @GetMapping("/developers/{id}")
    public ResponseEntity<List<ProjectResponse>> getProjectsByDeveloperId(@PathVariable Long id) {
        List<Project> projects = projectService.getProjectsByDeveloperId(id);

        if(projects == null || projects.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(projects.stream()
                .map(ProjectResponse::fromEntity)
                .toList());
    }

    @PostMapping
    public ResponseEntity<ProjectResponse> createProject(@RequestBody ProjectRequest projectRequest) {
        Project newProject = projectService.createProject(projectRequest.toEntity());

        if(newProject == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ProjectResponse.fromEntity(newProject));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjectResponse> replaceProject(@PathVariable Long id,
                                                           @RequestBody ProjectRequest projectRequest) {
        Project updatedProject = projectService.replaceProject(id, projectRequest.toEntity());

        if(updatedProject == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok().body(ProjectResponse.fromEntity(updatedProject));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Project> updateProject(@PathVariable Long id,
                                                 @RequestBody Map<String, Object> updatedValues) {
        Project updatedProject = projectService.updateProject(id, updatedValues);

        if(updatedProject == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok().body(updatedProject);
    }



}
