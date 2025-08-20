package com.campusconnect.teachersportal.application.assessments;

import com.campusconnect.teachersportal.application.assessments.ports.in.iAssessmentsQuery;
import com.campusconnect.teachersportal.application.assessments.ports.out.iAssessmentsRepository;
import com.campusconnect.teachersportal.domain.assessments.Assessment;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssessmentsService implements iAssessmentsQuery {
    
    private final iAssessmentsRepository assessmentsRepository;
    
    public AssessmentsService(iAssessmentsRepository assessmentsRepository) {
        this.assessmentsRepository = assessmentsRepository;
    }
    
    @Override
    public List<Assessment> getAssessmentsByCourse(String cursoId) {
        return assessmentsRepository.findByCursoId(cursoId);
    }
}
