package com.campusconnect.teachersportal.application.courses;

import com.campusconnect.teachersportal.application.courses.ports.in.iCoursesQuery;
import com.campusconnect.teachersportal.application.courses.ports.out.iBackofficePort;
import com.campusconnect.teachersportal.application.courses.ports.out.iCoursesRepository;
import com.campusconnect.teachersportal.domain.courses.Course;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class CoursesService implements iCoursesQuery {
    
    private final iCoursesRepository coursesRepository;
    private final iBackofficePort backofficePort;
    
    public CoursesService(iCoursesRepository coursesRepository, iBackofficePort backofficePort) {
        this.coursesRepository = coursesRepository;
        this.backofficePort = backofficePort;
    }
    
    @Override
    public List<Course> findCoursesByTeacher(String docenteId) {
        return coursesRepository.findCoursesByTeacher(docenteId);
    }
    
    @Override
    public Course getCourseDetails(String cursoId, String docenteId) {
        Optional<Course> course = coursesRepository.findById(cursoId);
        if (course.isEmpty()) {
            throw new RuntimeException("Course not found: " + cursoId);
        }
        return course.get();
    }
    
    @Override
    public List<Map<String, Object>> getCourseRoster(String cursoId, String docenteId) {
        List<String> studentIds = backofficePort.getRosterForCourse(cursoId);
        return studentIds.stream()
            .map(studentId -> Map.<String, Object>of(
                "alumnoId", studentId,
                "nombre", "Student " + studentId
            ))
            .collect(java.util.stream.Collectors.toList());
    }
    
    @Override
    public List<String> getRosterForCourse(String cursoId) {
        return backofficePort.getRosterForCourse(cursoId);
    }
}
