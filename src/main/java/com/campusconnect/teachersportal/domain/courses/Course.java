package com.campusconnect.teachersportal.domain.courses;

import com.campusconnect.teachersportal.common.enums.Modalidad;
import com.campusconnect.teachersportal.common.enums.Role;
import com.campusconnect.teachersportal.common.enums.Turno;

public record Course(
    String cursoId,
    String materiaId,
    String nombre,
    String codigo,
    String comision,
    Modalidad modalidad,
    String sede,
    String aula,
    String periodo,
    String horario,
    Role rolDocente
) {
    public record Horario(
        int diaSemana, // 1-7 (Monday-Sunday)
        Turno turno
    ) {}
}
