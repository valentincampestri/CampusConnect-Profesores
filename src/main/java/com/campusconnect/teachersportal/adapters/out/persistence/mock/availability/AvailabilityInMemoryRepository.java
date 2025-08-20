package com.campusconnect.teachersportal.adapters.out.persistence.mock.availability;

import com.campusconnect.teachersportal.application.availability.ports.out.iAvailabilityRepository;
import com.campusconnect.teachersportal.domain.availability.AvailabilityBlock;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Repository
@Profile("mock")
public class AvailabilityInMemoryRepository implements iAvailabilityRepository {
    
    private final ConcurrentHashMap<String, AvailabilityBlock> availability = new ConcurrentHashMap<>();
    
    @Override
    public List<AvailabilityBlock> findByDocenteId(String docenteId) {
        return availability.values().stream()
            .filter(block -> block.docenteId().equals(docenteId))
            .collect(Collectors.toList());
    }
    
    @Override
    public void save(AvailabilityBlock availabilityBlock) {
        String key = generateKey(availabilityBlock);
        availability.put(key, availabilityBlock);
    }
    
    @Override
    public void delete(String id) {
        availability.remove(id);
    }
    
    @Override
    public void deleteByDocenteId(String docenteId) {
        availability.entrySet().removeIf(entry -> 
            entry.getValue().docenteId().equals(docenteId));
    }
    
    @Override
    public boolean existsConflict(AvailabilityBlock block) {
        return availability.values().stream()
            .anyMatch(existing -> 
                existing.docenteId().equals(block.docenteId()) &&
                existing.diaSemana() == block.diaSemana() &&
                existing.turno().equals(block.turno()) &&
                !existing.id().equals(block.id())
            );
    }
    
    private String generateKey(AvailabilityBlock block) {
        return block.docenteId() + "_" + block.diaSemana() + "_" + block.turno();
    }
}
