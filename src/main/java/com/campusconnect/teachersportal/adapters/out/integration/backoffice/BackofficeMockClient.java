package com.campusconnect.teachersportal.adapters.out.integration.backoffice;

import com.campusconnect.teachersportal.application.courses.ports.out.iBackofficePort;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
@Profile("mock")
public class BackofficeMockClient implements iBackofficePort {
    
    @Override
    public List<String> getRosterForCourse(String cursoId) {
        // Mock implementation - return sample student IDs
        return List.of("ALU001", "ALU002", "ALU003", "ALU004", "ALU005");
    }
}
