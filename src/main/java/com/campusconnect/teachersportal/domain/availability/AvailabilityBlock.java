package com.campusconnect.teachersportal.domain.availability;

import com.campusconnect.teachersportal.common.enums.Modalidad;
import com.campusconnect.teachersportal.common.enums.Turno;

import java.util.List;

public record AvailabilityBlock(
    String id,
    String docenteId,
    int diaSemana, // 1-7 (Monday-Sunday)
    Turno turno,
    Modalidad modalidad,
    List<String> sedes,
    List<String> materias
) {}
