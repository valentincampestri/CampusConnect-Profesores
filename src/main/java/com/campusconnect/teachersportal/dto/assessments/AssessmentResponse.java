package com.campusconnect.teachersportal.dto.assessments;

import java.time.LocalDate;

public record AssessmentResponse(
    String assessmentId,
    String cursoId,
    String nombre,
    String tipo,
    LocalDate fecha,
    Double puntajeMaximo
) {}
