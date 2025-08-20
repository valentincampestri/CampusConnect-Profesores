package com.campusconnect.teachersportal.attendance.service;

import com.campusconnect.teachersportal.attendance.domain.AsistenciaPorFecha;
import com.campusconnect.teachersportal.attendance.dto.AttendanceRequest;
import com.campusconnect.teachersportal.attendance.repository.AttendanceRepository;
import com.campusconnect.teachersportal.common.enums.EstadoAsistencia;
import com.campusconnect.teachersportal.common.enums.Modalidad;
import com.campusconnect.teachersportal.common.enums.Role;
import com.campusconnect.teachersportal.common.enums.Turno;
import com.campusconnect.teachersportal.common.errors.ErrorCodes;
import com.campusconnect.teachersportal.common.exceptions.BusinessException;
import com.campusconnect.teachersportal.courses.domain.Course;
import com.campusconnect.teachersportal.courses.repository.CourseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.test.util.ReflectionTestUtils;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AttendanceServiceTest {

    @Mock
    private AttendanceRepository attendanceRepository;

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private Authentication authentication;

    @InjectMocks
    private AttendanceService attendanceService;

    private Course testCourse;
    private String docenteId = "DOC-1";
    private String cursoId = "CUR-1";

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(attendanceService, "timezone", "America/Argentina/Buenos_Aires");
        
        testCourse = new Course(
            cursoId,
            "MAT-001",
            "Algoritmos",
            "COM-A",
            Modalidad.PRESENCIAL,
            "Montserrat",
            "B-204",
            "2025Q2",
            new Course.Horario(1, Turno.NOCHE), // Monday
            Role.TITULAR
        );
    }

    @Test
    void updateAttendance_ShouldRejectFutureDate() {
        // Given
        LocalDate futureDate = LocalDate.now().plusDays(1);
        AttendanceRequest request = new AttendanceRequest(List.of(
            new AttendanceRequest.AttendanceItemRequest("ALU-1", EstadoAsistencia.P)
        ));

        when(courseRepository.isTeacherAssigned(docenteId, cursoId)).thenReturn(true);
        when(authentication.getAuthorities()).thenReturn(List.of(new SimpleGrantedAuthority("ROLE_TITULAR")));
        when(courseRepository.findById(cursoId)).thenReturn(Optional.of(testCourse));

        // When & Then
        BusinessException exception = assertThrows(BusinessException.class, () ->
            attendanceService.updateAttendance(docenteId, cursoId, futureDate, request, authentication)
        );

        assertEquals(ErrorCodes.ATTENDANCE_TOO_EARLY, exception.getCode());
    }

    @Test
    void updateAttendance_ShouldRejectWrongWeekday() {
        // Given
        LocalDate wrongWeekday = LocalDate.now().with(java.time.DayOfWeek.TUESDAY); // Course is on Monday
        AttendanceRequest request = new AttendanceRequest(List.of(
            new AttendanceRequest.AttendanceItemRequest("ALU-1", EstadoAsistencia.P)
        ));

        when(courseRepository.isTeacherAssigned(docenteId, cursoId)).thenReturn(true);
        when(authentication.getAuthorities()).thenReturn(List.of(new SimpleGrantedAuthority("ROLE_TITULAR")));
        when(courseRepository.findById(cursoId)).thenReturn(Optional.of(testCourse));

        // When & Then
        BusinessException exception = assertThrows(BusinessException.class, () ->
            attendanceService.updateAttendance(docenteId, cursoId, wrongWeekday, request, authentication)
        );

        assertEquals(ErrorCodes.INVALID_CLASS_DATE, exception.getCode());
    }

    @Test
    void updateAttendance_ShouldAllowAyudanteAccess() {
        // Given
        LocalDate validDate = LocalDate.now().with(java.time.DayOfWeek.MONDAY);
        AttendanceRequest request = new AttendanceRequest(List.of(
            new AttendanceRequest.AttendanceItemRequest("ALU-1", EstadoAsistencia.P)
        ));

        when(courseRepository.isTeacherAssigned(docenteId, cursoId)).thenReturn(true);
        when(authentication.getAuthorities()).thenReturn(List.of(new SimpleGrantedAuthority("ROLE_AYUDANTE")));
        when(courseRepository.findById(cursoId)).thenReturn(Optional.of(testCourse));

        // When & Then
        assertDoesNotThrow(() ->
            attendanceService.updateAttendance(docenteId, cursoId, validDate, request, authentication)
        );

        verify(attendanceRepository).save(any(AsistenciaPorFecha.class));
    }
}
