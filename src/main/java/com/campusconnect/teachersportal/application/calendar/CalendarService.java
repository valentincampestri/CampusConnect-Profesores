package com.campusconnect.teachersportal.application.calendar;

import com.campusconnect.teachersportal.application.calendar.ports.in.iCalendarQuery;
import com.campusconnect.teachersportal.application.courses.ports.out.iCoursesRepository;
import com.campusconnect.teachersportal.domain.courses.Course;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CalendarService implements iCalendarQuery {
    
    private final iCoursesRepository coursesRepository;
    
    public CalendarService(iCoursesRepository coursesRepository) {
        this.coursesRepository = coursesRepository;
    }
    
    @Override
    public Map<String, Object> getCalendarForTeacher(String docenteId, LocalDate startDate, LocalDate endDate) {
        List<Course> courses = coursesRepository.findCoursesByTeacher(docenteId);
        
        Map<String, Object> calendar = new HashMap<>();
        calendar.put("startDate", startDate);
        calendar.put("endDate", endDate);
        calendar.put("courses", courses);
        
        return calendar;
    }
}
