package com.campusconnect.teachersportal.application.grades.ports.out;

public interface iNotificationsPort {
    void publishGradeNotification(String assessmentId, String eventId);
}
