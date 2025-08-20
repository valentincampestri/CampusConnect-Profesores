package com.campusconnect.teachersportal.application.attendance;

import com.campusconnect.teachersportal.application.attendance.ports.in.iAttendanceUseCase;
import com.campusconnect.teachersportal.application.attendance.ports.out.iAttendanceRepository;
import com.campusconnect.teachersportal.application.courses.ports.out.iCoursesRepository;
import com.campusconnect.teachersportal.common.enums.Role;
import com.campusconnect.teachersportal.common.errors.ErrorCodes;
import com.campusconnect.teachersportal.common.exceptions.BusinessException;
import com.campusconnect.teachersportal.domain.attendance.AsistenciaPorFecha;
import com.campusconnect.teachersportal.domain.courses.Course;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;

@Service
public class AttendanceService implements iAttendanceUseCase {
    
    private final iAttendanceRepository attendanceRepository;
    private final iCoursesRepository coursesRepository;
    
    @Value("${teachers-portal.timezone:America/Argentina/Buenos_Aires}")
    private String timezone;
    
    public AttendanceService(iAttendanceRepository attendanceRepository, iCoursesRepository coursesRepository) {
        this.attendanceRepository = attendanceRepository;
        this.coursesRepository = coursesRepository;
    }
    
    @Override
    public Optional<AsistenciaPorFecha> getAttendanceByDate(String cursoId, LocalDate fecha) {
        return attendanceRepository.findByCursoIdAndFecha(cursoId, fecha);
    }
    
    @Override
    public void updateAttendance(String cursoId, LocalDate fecha, List<AsistenciaPorFecha.AttendanceItem> items, String docenteId) {
        validateAttendanceDate(cursoId, fecha);
        
        AsistenciaPorFecha attendance = new AsistenciaPorFecha(cursoId, fecha, items);
        attendanceRepository.save(attendance);
    }
    
    @Override
    public List<AsistenciaPorFecha> getAttendanceSummary(String cursoId) {
        return attendanceRepository.findByCursoId(cursoId);
    }
    
    private void validateAttendanceDate(String cursoId, LocalDate fecha) {
        LocalDate today = LocalDate.now(ZoneId.of(timezone));
        
        if (fecha.isAfter(today)) {
            throw new BusinessException(ErrorCodes.ATTENDANCE_TOO_EARLY, 
                "Cannot take attendance for future dates");
        }
        
        Optional<Course> courseOpt = coursesRepository.findById(cursoId);
        if (courseOpt.isPresent()) {
            Course course = courseOpt.get();
            // Parse day from horario string (assuming format like "Monday 10:00-12:00")
            String horario = course.horario();
            DayOfWeek expectedDay = DayOfWeek.MONDAY; // Default fallback
            if (horario.toLowerCase().contains("monday")) expectedDay = DayOfWeek.MONDAY;
            else if (horario.toLowerCase().contains("tuesday")) expectedDay = DayOfWeek.TUESDAY;
            else if (horario.toLowerCase().contains("wednesday")) expectedDay = DayOfWeek.WEDNESDAY;
            else if (horario.toLowerCase().contains("thursday")) expectedDay = DayOfWeek.THURSDAY;
            else if (horario.toLowerCase().contains("friday")) expectedDay = DayOfWeek.FRIDAY;
            if (fecha.getDayOfWeek() != expectedDay) {
                throw new BusinessException(ErrorCodes.INVALID_CLASS_DATE, 
                    "Attendance date does not match course schedule");
            }
        }
    }
    
    public void validateTeacherAccess(String docenteId, String cursoId, Authentication auth) {
        boolean hasRole = auth.getAuthorities().stream()
            .map(GrantedAuthority::getAuthority)
            .anyMatch(role -> role.equals("ROLE_" + Role.TITULAR.name()) || role.equals("ROLE_" + Role.AYUDANTE.name()));
        
        if (!hasRole) {
            throw new BusinessException(ErrorCodes.FORBIDDEN_ROLE, "Access denied");
        }
        
        List<Course> teacherCourses = coursesRepository.findCoursesByTeacher(docenteId);
        boolean hasAccess = teacherCourses.stream()
            .anyMatch(course -> course.cursoId().equals(cursoId));
        
        if (!hasAccess) {
            throw new BusinessException(ErrorCodes.FORBIDDEN_ROLE, "Teacher does not have access to this course");
        }
    }
}
