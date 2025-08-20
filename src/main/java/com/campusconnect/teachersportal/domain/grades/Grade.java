package com.campusconnect.teachersportal.domain.grades;

public record Grade(
    String alumnoId,
    String assessmentId,
    Double puntaje, // 0-10
    String comentarios,
    boolean publicado
) {}
