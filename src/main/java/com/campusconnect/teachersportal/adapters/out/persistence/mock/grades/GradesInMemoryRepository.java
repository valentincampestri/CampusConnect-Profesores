package com.campusconnect.teachersportal.adapters.out.persistence.mock.grades;

import com.campusconnect.teachersportal.application.grades.ports.out.iGradesRepository;
import com.campusconnect.teachersportal.domain.grades.Grade;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Repository
@Profile("mock")
public class GradesInMemoryRepository implements iGradesRepository {
    
    private final ConcurrentHashMap<String, Grade> grades = new ConcurrentHashMap<>();
    
    @Override
    public List<Grade> findByAssessmentId(String assessmentId) {
        return grades.values().stream()
            .filter(grade -> grade.assessmentId().equals(assessmentId))
            .collect(Collectors.toList());
    }
    
    @Override
    public Optional<Grade> findByAssessmentIdAndAlumnoId(String assessmentId, String alumnoId) {
        return grades.values().stream()
            .filter(grade -> grade.assessmentId().equals(assessmentId) && grade.alumnoId().equals(alumnoId))
            .findFirst();
    }
    
    @Override
    public void save(Grade grade) {
        String key = grade.assessmentId() + "_" + grade.alumnoId();
        grades.put(key, grade);
    }
    
    @Override
    public void saveAll(List<Grade> gradeList) {
        gradeList.forEach(this::save);
    }
}
