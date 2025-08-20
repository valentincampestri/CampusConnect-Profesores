package com.campusconnect.teachersportal.application.courses.ports.in;

import com.campusconnect.teachersportal.domain.courses.Course;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface iCoursesQuery {
    List<Course> findCoursesByTeacher(String docenteId);
    Course getCourseDetails(String cursoId, String docenteId);
    List<Map<String, Object>> getCourseRoster(String cursoId, String docenteId);
    List<String> getRosterForCourse(String cursoId);
}
