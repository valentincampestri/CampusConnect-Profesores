package com.campusconnect.teachersportal.grades.service;

import com.campusconnect.teachersportal.assessments.domain.Assessment;
import com.campusconnect.teachersportal.assessments.repository.AssessmentRepository;
import com.campusconnect.teachersportal.common.errors.ErrorCodes;
import com.campusconnect.teachersportal.common.exceptions.BusinessException;
import com.campusconnect.teachersportal.courses.repository.CourseRepository;
import com.campusconnect.teachersportal.grades.dto.GradeRequest;
import com.campusconnect.teachersportal.grades.repository.GradeRepository;
import com.campusconnect.teachersportal.integration.NotificationsPublisher;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GradeServiceTest {

    @Mock
    private GradeRepository gradeRepository;

    @Mock
    private AssessmentRepository assessmentRepository;

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private NotificationsPublisher notificationsPublisher;

    @Mock
    private IdempotencyService idempotencyService;

    @Mock
    private Authentication authentication;

    @InjectMocks
    private GradeService gradeService;

    private String docenteId = "DOC-1";
    private String assessmentId = "ASS-1";
    private String cursoId = "CUR-1";

    @BeforeEach
    void setUp() {
        Assessment testAssessment = new Assessment(assessmentId, cursoId, "Parcial 1", LocalDate.now());
        when(assessmentRepository.findById(assessmentId)).thenReturn(Optional.of(testAssessment));
        when(courseRepository.isTeacherAssigned(docenteId, cursoId)).thenReturn(true);
    }

    @Test
    void updateAssessmentGrades_ShouldRejectAyudanteAccess() {
        // Given
        when(authentication.getAuthorities()).thenReturn(List.of(new SimpleGrantedAuthority("ROLE_AYUDANTE")));
        
        List<GradeRequest> requests = List.of(
            new GradeRequest("ALU-1", 8)
        );

        // When & Then
        BusinessException exception = assertThrows(BusinessException.class, () ->
            gradeService.updateAssessmentGrades(docenteId, assessmentId, requests, authentication)
        );

        assertEquals(ErrorCodes.FORBIDDEN_ROLE, exception.getCode());
    }

    @Test
    void updateAssessmentGrades_ShouldRejectInvalidGrade() {
        // Given
        when(authentication.getAuthorities()).thenReturn(List.of(new SimpleGrantedAuthority("ROLE_TITULAR")));
        
        List<GradeRequest> requests = List.of(
            new GradeRequest("ALU-1", 11) // Invalid grade > 10
        );

        // When & Then
        BusinessException exception = assertThrows(BusinessException.class, () ->
            gradeService.updateAssessmentGrades(docenteId, assessmentId, requests, authentication)
        );

        assertEquals(ErrorCodes.GRADE_OUT_OF_RANGE, exception.getCode());
    }

    @Test
    void publishAssessmentGrades_ShouldBeIdempotent() {
        // Given
        String idempotencyKey = "test-key-123";
        when(authentication.getAuthorities()).thenReturn(List.of(new SimpleGrantedAuthority("ROLE_TITULAR")));
        when(idempotencyService.isProcessed(idempotencyKey)).thenReturn(true);

        // When
        gradeService.publishAssessmentGrades(docenteId, assessmentId, idempotencyKey, authentication);

        // Then
        verify(gradeRepository, never()).saveAll(any());
        verify(notificationsPublisher, never()).publishGradePublished(any(), any(), any());
    }
}
