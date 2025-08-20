package com.campusconnect.teachersportal.application.assessments.ports.out;

import com.campusconnect.teachersportal.domain.assessments.Assessment;

import java.util.List;
import java.util.Optional;

public interface iAssessmentsRepository {
    List<Assessment> findByCursoId(String cursoId);
    Optional<Assessment> findById(String assessmentId);
    void save(Assessment assessment);
}
