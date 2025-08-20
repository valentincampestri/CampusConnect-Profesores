package com.campusconnect.teachersportal.application.calendar.ports.in;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface iCalendarQuery {
    Map<String, Object> getCalendarForTeacher(String docenteId, LocalDate startDate, LocalDate endDate);
}
