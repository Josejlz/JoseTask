package com.josejlz.joseflow.controller;

import com.josejlz.joseflow.dto.*;
import com.josejlz.joseflow.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService){
        this.projectService = projectService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProjectResponse create(@Valid @RequestBody CreateProjectRequest request){
        return projectService.create(request);
    }

    @GetMapping("/{id}")
    public ProjectResponse getById(@PathVariable Long id){
        return projectService.getById(id);
    }

    @GetMapping
    public List<ProjectResponse> getAll(@RequestParam(required = false) Long ownerId)
    {
        return projectService.getAll(ownerId);
    }

    @PutMapping("/{id}")
    public ProjectResponse update(@PathVariable Long id, @Valid @RequestBody UpdateProjectRequest request){
        return projectService.update(id, request);
    }

    @DeleteMapping({"/{id}"})
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){
        projectService.delete(id);
    }

}
