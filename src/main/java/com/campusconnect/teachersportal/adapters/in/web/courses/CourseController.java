package com.campusconnect.teachersportal.adapters.in.web.courses;

import com.campusconnect.teachersportal.application.courses.ports.in.iCoursesQuery;
import com.campusconnect.teachersportal.domain.courses.Course;
import com.campusconnect.teachersportal.dto.courses.CourseResponse;
import com.campusconnect.teachersportal.dto.courses.RosterResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/teachers/me")
@Tag(name = "Courses", description = "Course management endpoints")
@SecurityRequirement(name = "bearerAuth")
public class CourseController {

    private final iCoursesQuery coursesQuery;

    public CourseController(iCoursesQuery coursesQuery) {
        this.coursesQuery = coursesQuery;
    }

    @GetMapping("/courses")
    @Operation(summary = "Get teacher courses", description = "Get courses assigned to the authenticated teacher")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Courses retrieved successfully"),
        @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public ResponseEntity<List<CourseResponse>> getTeacherCourses(
            @Parameter(description = "Period filter (e.g., 2025Q1)") @RequestParam(required = false) String period,
            Authentication authentication) {
        String docenteId = authentication.getName();
        List<Course> courses = coursesQuery.findCoursesByTeacher(docenteId);
        
        List<CourseResponse> response = courses.stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
        
        return ResponseEntity.ok(response);
    }

    @GetMapping("/courses/{courseId}")
    @Operation(summary = "Get course details", description = "Get detailed information about a specific course")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Course details retrieved successfully"),
        @ApiResponse(responseCode = "403", description = "Teacher not assigned to this course"),
        @ApiResponse(responseCode = "404", description = "Course not found")
    })
    public ResponseEntity<CourseResponse> getCourseDetails(
            @Parameter(description = "Course ID") @PathVariable String courseId,
            Authentication authentication) {
        String docenteId = authentication.getName();
        Course course = coursesQuery.getCourseDetails(courseId, docenteId);
        
        CourseResponse response = mapToResponse(course);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/courses/{courseId}/roster")
    @Operation(summary = "Get course roster", description = "Get the list of students enrolled in the course")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Course roster retrieved successfully"),
        @ApiResponse(responseCode = "403", description = "Teacher not assigned to this course"),
        @ApiResponse(responseCode = "404", description = "Course not found")
    })
    public ResponseEntity<RosterResponse> getCourseRoster(
            @Parameter(description = "Course ID") @PathVariable String courseId,
            Authentication authentication) {
        String docenteId = authentication.getName();
        List<Map<String, Object>> students = coursesQuery.getCourseRoster(courseId, docenteId);
        
        RosterResponse response = new RosterResponse(courseId, students);
        return ResponseEntity.ok(response);
    }
    
    private CourseResponse mapToResponse(Course course) {
        return new CourseResponse(
            course.cursoId(),
            course.nombre(),
            course.codigo(),
            course.periodo(),
            course.horario(),
            course.aula()
        );
    }
}
