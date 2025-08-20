package com.campusconnect.teachersportal.application.attendance.ports.in;

import com.campusconnect.teachersportal.domain.attendance.AsistenciaPorFecha;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface iAttendanceUseCase {
    Optional<AsistenciaPorFecha> getAttendanceByDate(String cursoId, LocalDate fecha);
    void updateAttendance(String cursoId, LocalDate fecha, List<AsistenciaPorFecha.AttendanceItem> items, String docenteId);
    List<AsistenciaPorFecha> getAttendanceSummary(String cursoId);
}
