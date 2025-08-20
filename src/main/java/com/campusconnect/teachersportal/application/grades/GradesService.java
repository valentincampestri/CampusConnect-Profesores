package com.campusconnect.teachersportal.application.grades;

import com.campusconnect.teachersportal.application.grades.ports.in.iGradesUseCase;
import com.campusconnect.teachersportal.application.grades.ports.out.iGradesRepository;
import com.campusconnect.teachersportal.application.grades.ports.out.iNotificationsPort;
import com.campusconnect.teachersportal.application.assessments.ports.out.iAssessmentsRepository;
import com.campusconnect.teachersportal.application.courses.ports.out.iCoursesRepository;
import com.campusconnect.teachersportal.common.errors.ErrorCodes;
import com.campusconnect.teachersportal.common.exceptions.BusinessException;
import com.campusconnect.teachersportal.common.utils.IdempotencyService;
import com.campusconnect.teachersportal.domain.grades.Grade;
import com.campusconnect.teachersportal.domain.assessments.Assessment;
import com.campusconnect.teachersportal.domain.courses.Course;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GradesService implements iGradesUseCase {
    
    private final iGradesRepository gradesRepository;
    private final iAssessmentsRepository assessmentsRepository;
    private final iCoursesRepository coursesRepository;
    private final iNotificationsPort notificationsPort;
    private final IdempotencyService idempotencyService;
    
    public GradesService(iGradesRepository gradesRepository,
                        iAssessmentsRepository assessmentsRepository,
                        iCoursesRepository coursesRepository,
                        iNotificationsPort notificationsPort,
                        IdempotencyService idempotencyService) {
        this.gradesRepository = gradesRepository;
        this.assessmentsRepository = assessmentsRepository;
        this.coursesRepository = coursesRepository;
        this.notificationsPort = notificationsPort;
        this.idempotencyService = idempotencyService;
    }
    
    @Override
    public List<Grade> getGradesByAssessment(String assessmentId) {
        return gradesRepository.findByAssessmentId(assessmentId);
    }
    
    @Override
    public void updateGrades(String assessmentId, List<Grade> grades, String docenteId) {
        validateTeacherAccessToAssessment(docenteId, assessmentId);
        validateGrades(grades);
        
        gradesRepository.saveAll(grades);
    }
    
    @Override
    public void publishGrades(String assessmentId, String docenteId, String idempotencyKey) {
        validateTeacherAccessToAssessment(docenteId, assessmentId);
        
        if (idempotencyService.isProcessed(idempotencyKey)) {
            return; // Already processed
        }
        
        List<Grade> grades = gradesRepository.findByAssessmentId(assessmentId);
        List<Grade> publishedGrades = grades.stream()
            .map(grade -> new Grade(grade.alumnoId(), grade.assessmentId(), grade.puntaje(), grade.comentarios(), true))
            .toList();
        
        gradesRepository.saveAll(publishedGrades);
        notificationsPort.publishGradeNotification(assessmentId, idempotencyKey);
        idempotencyService.markProcessed(idempotencyKey);
    }
    
    private void validateGrades(List<Grade> grades) {
        for (Grade grade : grades) {
            if (grade.puntaje() != null && (grade.puntaje() < 0 || grade.puntaje() > 10)) {
                throw new BusinessException(ErrorCodes.GRADE_OUT_OF_RANGE, 
                    "Grade must be between 0 and 10");
            }
        }
    }
    
    private void validateTeacherAccessToAssessment(String docenteId, String assessmentId) {
        List<Assessment> assessments = assessmentsRepository.findByCursoId(""); // Need to get cursoId from assessment
        // Implementation would check if teacher has access to the course containing this assessment
    }
    
    public void validateTitularAccess(Authentication auth) {
        boolean isTitular = auth.getAuthorities().stream()
            .map(GrantedAuthority::getAuthority)
            .anyMatch(role -> role.equals("ROLE_TITULAR"));
        
        if (!isTitular) {
            throw new BusinessException(ErrorCodes.FORBIDDEN_ROLE, 
                "Only TITULAR teachers can modify grades");
        }
    }
}
