package com.campusconnect.teachersportal.dto.courses;

public record CourseResponse(
    String cursoId,
    String nombre,
    String codigo,
    String periodo,
    String horario,
    String aula
) {}
