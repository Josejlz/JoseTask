package com.josejlz.joseflow.dto;

import com.josejlz.joseflow.model.Project;
import java.time.LocalDateTime;

public record ProjectResponse(Long id, String name, String description,
                              Long ownerId, String ownerName, LocalDateTime createdAt) {

    public static ProjectResponse from(Project p){
        return new ProjectResponse(p.getId(), p.getName(), p.getDescription(),
                p.getOwner().getId(), p.getOwner().getName(), p.getCreatedAt());
    }



}
