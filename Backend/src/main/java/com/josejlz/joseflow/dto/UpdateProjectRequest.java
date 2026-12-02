package com.josejlz.joseflow.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UpdateProjectRequest(
    @NotBlank String name,
    String description
) { }
