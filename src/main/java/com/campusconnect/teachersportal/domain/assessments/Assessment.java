package com.campusconnect.teachersportal.domain.assessments;

import java.time.LocalDate;

public record Assessment(
    String assessmentId,
    String cursoId,
    String nombre,
    String tipo,
    LocalDate fecha,
    Double puntajeMaximo
) {}
