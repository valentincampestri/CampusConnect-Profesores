package com.campusconnect.teachersportal.application.assessments.ports.in;

import com.campusconnect.teachersportal.domain.assessments.Assessment;

import java.util.List;

public interface iAssessmentsQuery {
    List<Assessment> getAssessmentsByCourse(String cursoId);
}
