package com.campusconnect.teachersportal.application.availability.ports.in;

import com.campusconnect.teachersportal.domain.availability.AvailabilityBlock;

import java.util.List;

public interface iAvailabilityUseCase {
    List<AvailabilityBlock> getTeacherAvailability(String docenteId);
    void updateTeacherAvailability(String docenteId, List<AvailabilityBlock> blocks);
}
