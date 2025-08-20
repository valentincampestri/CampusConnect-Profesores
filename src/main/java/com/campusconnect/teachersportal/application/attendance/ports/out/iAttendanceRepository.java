package com.campusconnect.teachersportal.application.attendance.ports.out;

import com.campusconnect.teachersportal.domain.attendance.AsistenciaPorFecha;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface iAttendanceRepository {
    Optional<AsistenciaPorFecha> findByCursoIdAndFecha(String cursoId, LocalDate fecha);
    void save(AsistenciaPorFecha asistencia);
    List<AsistenciaPorFecha> findByCursoId(String cursoId);
}
