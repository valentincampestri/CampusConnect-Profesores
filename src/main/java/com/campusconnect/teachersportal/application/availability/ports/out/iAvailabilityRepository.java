package com.campusconnect.teachersportal.application.availability.ports.out;

import com.campusconnect.teachersportal.domain.availability.AvailabilityBlock;

import java.util.List;

public interface iAvailabilityRepository {
    List<AvailabilityBlock> findByDocenteId(String docenteId);
    void save(AvailabilityBlock block);
    void delete(String id);
    void deleteByDocenteId(String docenteId);
    boolean existsConflict(AvailabilityBlock block);
}
