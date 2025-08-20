package com.campusconnect.teachersportal.application.courses.ports.out;

import com.campusconnect.teachersportal.domain.courses.Course;

import java.util.List;
import java.util.Optional;

public interface iCoursesRepository {
    List<Course> findCoursesByTeacher(String docenteId);
    Optional<Course> findById(String cursoId);
    void save(Course course);
    void assignTeacherToCourse(String docenteId, String cursoId);
}
