package com.campusconnect.teachersportal.application.courses.ports.out;

import java.util.List;

public interface iBackofficePort {
    List<String> getRosterForCourse(String cursoId);
}
