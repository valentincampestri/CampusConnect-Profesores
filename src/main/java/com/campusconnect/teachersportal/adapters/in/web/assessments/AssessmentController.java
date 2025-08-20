package com.campusconnect.teachersportal.adapters.in.web.assessments;

import com.campusconnect.teachersportal.application.assessments.ports.in.iAssessmentsQuery;
import com.campusconnect.teachersportal.application.grades.ports.in.iGradesUseCase;
import com.campusconnect.teachersportal.domain.assessments.Assessment;
import com.campusconnect.teachersportal.domain.grades.Grade;
import com.campusconnect.teachersportal.dto.assessments.AssessmentResponse;
import com.campusconnect.teachersportal.dto.grades.GradeRequest;
import com.campusconnect.teachersportal.dto.grades.GradeResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/teaching")
@Tag(name = "Assessments & Grades", description = "Assessment and grade management endpoints")
@SecurityRequirement(name = "bearerAuth")
public class AssessmentController {

    private final iAssessmentsQuery assessmentsQuery;
    private final iGradesUseCase gradesUseCase;

    public AssessmentController(iAssessmentsQuery assessmentsQuery, iGradesUseCase gradesUseCase) {
        this.assessmentsQuery = assessmentsQuery;
        this.gradesUseCase = gradesUseCase;
    }

    @GetMapping("/courses/{courseId}/assessments")
    @Operation(summary = "Get course assessments", description = "Get all assessments for a specific course")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Assessments retrieved successfully"),
        @ApiResponse(responseCode = "403", description = "Teacher not assigned to this course"),
        @ApiResponse(responseCode = "404", description = "Course not found")
    })
    public ResponseEntity<List<AssessmentResponse>> getCourseAssessments(
            @Parameter(description = "Course ID") @PathVariable String courseId,
            Authentication auth) {
        
        String docenteId = auth.getName();
        List<Assessment> assessments = assessmentsQuery.getAssessmentsByCourse(courseId);
        
        List<AssessmentResponse> response = assessments.stream()
            .map(this::mapToAssessmentResponse)
            .collect(Collectors.toList());
        
        return ResponseEntity.ok(response);
    }

    @GetMapping("/assessments/{assessmentId}/grades")
    @Operation(summary = "Get assessment grades", description = "Get all grades for a specific assessment")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Grades retrieved successfully"),
        @ApiResponse(responseCode = "403", description = "Teacher not assigned to this assessment"),
        @ApiResponse(responseCode = "404", description = "Assessment not found")
    })
    public ResponseEntity<List<GradeResponse>> getAssessmentGrades(
            @Parameter(description = "Assessment ID") @PathVariable String assessmentId,
            Authentication auth) {
        
        String docenteId = auth.getName();
        List<Grade> grades = gradesUseCase.getGradesByAssessment(assessmentId);
        
        List<GradeResponse> response = grades.stream()
            .map(this::mapToGradeResponse)
            .collect(Collectors.toList());
        
        return ResponseEntity.ok(response);
    }

    @PutMapping("/assessments/{assessmentId}/grades")
    @Operation(summary = "Update grades", description = "Update grades for an assessment")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Grades updated successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid grade data"),
        @ApiResponse(responseCode = "403", description = "Teacher not authorized to modify grades")
    })
    @PreAuthorize("hasRole('TITULAR')")
    public ResponseEntity<List<GradeResponse>> updateGrades(
            @Parameter(description = "Assessment ID") @PathVariable String assessmentId,
            @Valid @RequestBody List<GradeRequest> gradeRequests,
            Authentication auth) {
        
        String docenteId = auth.getName();
        // Convert GradeRequest DTOs to Grade domain objects
        List<Grade> gradesToUpdate = gradeRequests.stream()
            .map(request -> new Grade(
                request.alumnoId(),
                assessmentId,
                request.puntaje(),
                request.comentarios(),
                false
            ))
            .collect(Collectors.toList());
        
        gradesUseCase.updateGrades(assessmentId, gradesToUpdate, docenteId);
        List<Grade> updatedGrades = gradesUseCase.getGradesByAssessment(assessmentId);
        
        List<GradeResponse> response = updatedGrades.stream()
            .map(this::mapToGradeResponse)
            .collect(Collectors.toList());
        
        return ResponseEntity.ok(response);
    }

    @PostMapping("/assessments/{assessmentId}/publish")
    @Operation(summary = "Publish grades", description = "Publish grades for an assessment")
    @ApiResponse(responseCode = "200", description = "Grades published successfully")
    @PreAuthorize("hasRole('TITULAR')")
    public ResponseEntity<Void> publishGrades(
            @Parameter(description = "Assessment ID") @PathVariable String assessmentId,
            Authentication auth) {
        
        String docenteId = auth.getName();
        gradesUseCase.publishGrades(assessmentId, docenteId, "TITULAR");
        
        return ResponseEntity.ok().build();
    }
    
    private AssessmentResponse mapToAssessmentResponse(Assessment assessment) {
        return new AssessmentResponse(
            assessment.assessmentId(),
            assessment.cursoId(),
            assessment.nombre(),
            assessment.tipo(),
            assessment.fecha(),
            assessment.puntajeMaximo()
        );
    }
    
    private GradeResponse mapToGradeResponse(Grade grade) {
        return new GradeResponse(
            grade.assessmentId(),
            grade.alumnoId(),
            grade.puntaje(),
            grade.comentarios()
        );
    }
}
