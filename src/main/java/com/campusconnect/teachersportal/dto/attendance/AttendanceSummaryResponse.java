package com.campusconnect.teachersportal.dto.attendance;

import java.time.LocalDate;
import java.util.List;

public record AttendanceSummaryResponse(
    String cursoId,
    List<AttendanceRecord> registros,
    AttendanceTotals totales
) {
    public record AttendanceRecord(
        LocalDate fecha,
        int totalAlumnos,
        int presentes,
        int ausentes
    ) {}
    
    public record AttendanceTotals(
        int totalClases,
        int totalAlumnos,
        int P, // Total presentes
        int A  // Total ausentes
    ) {}
}
