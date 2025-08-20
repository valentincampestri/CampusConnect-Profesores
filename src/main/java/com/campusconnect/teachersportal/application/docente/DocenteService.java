package com.campusconnect.teachersportal.application.docente;

import com.campusconnect.teachersportal.application.docente.ports.in.iDocenteUseCase;
import com.campusconnect.teachersportal.application.docente.ports.out.iDocenteRepository;
import com.campusconnect.teachersportal.domain.docente.Docente;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DocenteService implements iDocenteUseCase {
    
    private final iDocenteRepository docenteRepository;
    
    public DocenteService(iDocenteRepository docenteRepository) {
        this.docenteRepository = docenteRepository;
    }
    
    @Override
    public Optional<Docente> findByEmail(String email) {
        return docenteRepository.findByEmail(email);
    }
    
    @Override
    public Optional<Docente> findById(String docenteId) {
        return docenteRepository.findById(docenteId);
    }
}
