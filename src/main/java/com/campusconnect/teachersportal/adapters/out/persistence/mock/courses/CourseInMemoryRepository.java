package com.campusconnect.teachersportal.adapters.out.persistence.mock.courses;

import com.campusconnect.teachersportal.application.courses.ports.out.iCoursesRepository;
import com.campusconnect.teachersportal.domain.courses.Course;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Repository
@Profile("mock")
public class CourseInMemoryRepository implements iCoursesRepository {
    
    private final ConcurrentHashMap<String, Course> courses = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, List<String>> teacherCourses = new ConcurrentHashMap<>();
    
    @Override
    public void save(Course course) {
        courses.put(course.cursoId(), course);
    }
    
    @Override
    public Optional<Course> findById(String cursoId) {
        return Optional.ofNullable(courses.get(cursoId));
    }
    
    @Override
    public List<Course> findCoursesByTeacher(String docenteId) {
        return courses.values().stream()
            .filter(course -> isTeacherAssigned(docenteId, course.cursoId()))
            .collect(Collectors.toList());
    }
    
    @Override
    public void assignTeacherToCourse(String docenteId, String cursoId) {
        teacherCourses.computeIfAbsent(docenteId, k -> new java.util.ArrayList<>()).add(cursoId);
    }
    
    private boolean isTeacherAssigned(String docenteId, String cursoId) {
        List<String> assignedCourses = teacherCourses.get(docenteId);
        return assignedCourses != null && assignedCourses.contains(cursoId);
    }
}
