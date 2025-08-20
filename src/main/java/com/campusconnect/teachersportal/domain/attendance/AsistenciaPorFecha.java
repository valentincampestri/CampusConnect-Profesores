package com.campusconnect.teachersportal.domain.attendance;

import com.campusconnect.teachersportal.common.enums.EstadoAsistencia;

import java.time.LocalDate;
import java.util.List;

public record AsistenciaPorFecha(
    String cursoId,
    LocalDate fecha,
    List<AttendanceItem> items
) {
    public record AttendanceItem(
        String alumnoId,
        EstadoAsistencia estado
    ) {}
}
