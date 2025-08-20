package com.campusconnect.teachersportal.adapters.out.persistence.mock.assessments;

import com.campusconnect.teachersportal.application.assessments.ports.out.iAssessmentsRepository;
import com.campusconnect.teachersportal.domain.assessments.Assessment;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Repository
@Profile("mock")
public class AssessmentsInMemoryRepository implements iAssessmentsRepository {
    
    private final ConcurrentHashMap<String, Assessment> assessments = new ConcurrentHashMap<>();
    
    @Override
    public List<Assessment> findByCursoId(String cursoId) {
        return assessments.values().stream()
            .filter(assessment -> assessment.cursoId().equals(cursoId))
            .collect(Collectors.toList());
    }
    
    @Override
    public Optional<Assessment> findById(String assessmentId) {
        return Optional.ofNullable(assessments.get(assessmentId));
    }
    
    @Override
    public void save(Assessment assessment) {
        assessments.put(assessment.assessmentId(), assessment);
    }
}
