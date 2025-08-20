package com.campusconnect.teachersportal.dto.grades;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public record GradeRequest(
    @NotNull String alumnoId,
    @NotNull 
    @DecimalMin(value = "0", message = "Grade must be at least 0")
    @DecimalMax(value = "10", message = "Grade must be at most 10")
    Integer nota,
    @NotNull 
    @DecimalMin(value = "0.0", message = "Grade must be at least 0.0")
    @DecimalMax(value = "10.0", message = "Grade must be at most 10.0")
    Double puntaje,
    String comentarios
) {}
