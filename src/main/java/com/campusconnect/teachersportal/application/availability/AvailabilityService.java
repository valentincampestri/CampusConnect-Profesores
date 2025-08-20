package com.campusconnect.teachersportal.application.availability;

import com.campusconnect.teachersportal.application.availability.ports.in.iAvailabilityUseCase;
import com.campusconnect.teachersportal.application.availability.ports.out.iAvailabilityRepository;
import com.campusconnect.teachersportal.common.enums.Modalidad;
import com.campusconnect.teachersportal.common.errors.ErrorCodes;
import com.campusconnect.teachersportal.common.exceptions.BusinessException;
import com.campusconnect.teachersportal.domain.availability.AvailabilityBlock;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AvailabilityService implements iAvailabilityUseCase {
    
    private final iAvailabilityRepository availabilityRepository;
    
    public AvailabilityService(iAvailabilityRepository availabilityRepository) {
        this.availabilityRepository = availabilityRepository;
    }
    
    @Override
    public List<AvailabilityBlock> getTeacherAvailability(String docenteId) {
        return availabilityRepository.findByDocenteId(docenteId);
    }
    
    @Override
    public void updateTeacherAvailability(String docenteId, List<AvailabilityBlock> blocks) {
        validateAvailabilityBlocks(blocks);
        
        // Delete existing blocks
        availabilityRepository.deleteByDocenteId(docenteId);
        
        // Save new blocks
        for (AvailabilityBlock block : blocks) {
            if (availabilityRepository.existsConflict(block)) {
                throw new BusinessException(ErrorCodes.AVAILABILITY_DUPLICATE_BLOCK, 
                    "Duplicate availability block detected");
            }
            availabilityRepository.save(block);
        }
    }
    
    private void validateAvailabilityBlocks(List<AvailabilityBlock> blocks) {
        for (AvailabilityBlock block : blocks) {
            if (block.modalidad() == Modalidad.PRESENCIAL && 
                (block.sedes() == null || block.sedes().isEmpty())) {
                throw new BusinessException(ErrorCodes.INVALID_AVAILABILITY_VALUE, 
                    "PRESENCIAL availability must specify at least one sede");
            }
        }
    }
}
