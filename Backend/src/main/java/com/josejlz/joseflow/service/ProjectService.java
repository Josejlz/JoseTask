package com.josejlz.joseflow.service;

import com.josejlz.joseflow.dto.*;
import com.josejlz.joseflow.model.Project;
import com.josejlz.joseflow.model.User;
import  com.josejlz.joseflow.repository.ProjectRepository;
import com.josejlz.joseflow.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.beans.PropertyEditor;
import java.util.List;


@Service
@Transactional
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public ProjectService(ProjectRepository projectRepository, UserRepository userRepository){
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public ProjectResponse create(CreateProjectRequest request){
        User owner = userRepository.findById(request.ownerId())
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Dueño no encontrado"));
        Project saved = projectRepository.save(
            new Project(request.name(), request.description(), owner)
        );
        return ProjectResponse.from(saved);
    }

    public ProjectResponse getById(Long id){
        return ProjectResponse.from(findOrThrow(id));
    }

    public List<ProjectResponse> getAll(Long ownerId){
        List<Project> projects = (ownerId == null) ? projectRepository.findAll():projectRepository.findByOwnerId(ownerId);
        return projects.stream().map(ProjectResponse::from).toList();
    }

    @Transactional
    public ProjectResponse update(Long id, UpdateProjectRequest request){
        Project project = findOrThrow(id);
        project.update(request.name(), request.description());
        return ProjectResponse.from(project);
    }

    @Transactional
    public void delete(Long id){
        projectRepository.delete(findOrThrow(id));
    }

    public Project findOrThrow(Long id){
        return projectRepository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND, "Proyecto no encontrado"));
    }



}
