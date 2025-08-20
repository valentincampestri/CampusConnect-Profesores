package com.campusconnect.teachersportal.application.grades.ports.in;

import com.campusconnect.teachersportal.domain.grades.Grade;

import java.util.List;

public interface iGradesUseCase {
    List<Grade> getGradesByAssessment(String assessmentId);
    void updateGrades(String assessmentId, List<Grade> grades, String docenteId);
    void publishGrades(String assessmentId, String docenteId, String idempotencyKey);
}
