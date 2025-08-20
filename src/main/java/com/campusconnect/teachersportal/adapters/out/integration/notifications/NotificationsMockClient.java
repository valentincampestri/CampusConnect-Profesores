package com.campusconnect.teachersportal.adapters.out.integration.notifications;

import com.campusconnect.teachersportal.application.grades.ports.out.iNotificationsPort;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("mock")
public class NotificationsMockClient implements iNotificationsPort {
    
    @Override
    public void publishGradeNotification(String assessmentId, String docenteId) {
        // Mock implementation - log the notification
        System.out.println("Mock notification: Grade published for assessment " + assessmentId + 
                          " by teacher " + docenteId);
    }
}
