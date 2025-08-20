package com.campusconnect.teachersportal.dto.courses;

import java.util.List;
import java.util.Map;

public record RosterResponse(
    String cursoId,
    List<Map<String, Object>> students
) {}
