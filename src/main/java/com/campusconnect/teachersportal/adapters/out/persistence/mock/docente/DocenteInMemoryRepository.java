package com.campusconnect.teachersportal.adapters.out.persistence.mock.docente;

import com.campusconnect.teachersportal.application.docente.ports.out.iDocenteRepository;
import com.campusconnect.teachersportal.domain.docente.Docente;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
@Profile("mock")
public class DocenteInMemoryRepository implements iDocenteRepository {
    
    private final ConcurrentHashMap<String, Docente> docentes = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, String> emailToId = new ConcurrentHashMap<>();
    
    @Override
    public void save(Docente docente) {
        docentes.put(docente.docenteId(), docente);
        emailToId.put(docente.email(), docente.docenteId());
    }
    
    @Override
    public Optional<Docente> findById(String docenteId) {
        return Optional.ofNullable(docentes.get(docenteId));
    }
    
    @Override
    public Optional<Docente> findByEmail(String email) {
        String docenteId = emailToId.get(email);
        return docenteId != null ? findById(docenteId) : Optional.empty();
    }
}
