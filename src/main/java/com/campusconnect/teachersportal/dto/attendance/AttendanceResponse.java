package com.campusconnect.teachersportal.dto.attendance;

import com.campusconnect.teachersportal.common.enums.EstadoAsistencia;

import java.time.LocalDate;
import java.util.List;

public record AttendanceResponse(
    String cursoId,
    LocalDate fecha,
    List<AttendanceItemResponse> items
) {
    public record AttendanceItemResponse(
        String alumnoId,
        EstadoAsistencia estado
    ) {}
}
