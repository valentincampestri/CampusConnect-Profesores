package com.campusconnect.teachersportal.adapters.out.persistence.mock.attendance;

import com.campusconnect.teachersportal.application.attendance.ports.out.iAttendanceRepository;
import com.campusconnect.teachersportal.domain.attendance.AsistenciaPorFecha;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Repository
@Profile("mock")
public class AttendanceInMemoryRepository implements iAttendanceRepository {
    
    private final ConcurrentHashMap<String, AsistenciaPorFecha> attendance = new ConcurrentHashMap<>();
    
    @Override
    public Optional<AsistenciaPorFecha> findByCursoIdAndFecha(String cursoId, LocalDate fecha) {
        String key = generateKey(cursoId, fecha);
        return Optional.ofNullable(attendance.get(key));
    }
    
    @Override
    public void save(AsistenciaPorFecha asistencia) {
        String key = generateKey(asistencia.cursoId(), asistencia.fecha());
        attendance.put(key, asistencia);
    }
    
    @Override
    public List<AsistenciaPorFecha> findByCursoId(String cursoId) {
        return attendance.values().stream()
            .filter(a -> a.cursoId().equals(cursoId))
            .collect(Collectors.toList());
    }
    
    private String generateKey(String cursoId, LocalDate fecha) {
        return cursoId + "_" + fecha.toString();
    }
}
