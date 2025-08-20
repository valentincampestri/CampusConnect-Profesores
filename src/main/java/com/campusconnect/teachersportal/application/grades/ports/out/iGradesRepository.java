package com.campusconnect.teachersportal.application.grades.ports.out;

import com.campusconnect.teachersportal.domain.grades.Grade;

import java.util.List;
import java.util.Optional;

public interface iGradesRepository {
    List<Grade> findByAssessmentId(String assessmentId);
    Optional<Grade> findByAssessmentIdAndAlumnoId(String assessmentId, String alumnoId);
    void save(Grade grade);
    void saveAll(List<Grade> grades);
}
