package com.campusconnect.teachersportal.dto.grades;

public record GradeResponse(
    String assessmentId,
    String alumnoId,
    Double puntaje,
    String comentarios
) {}
