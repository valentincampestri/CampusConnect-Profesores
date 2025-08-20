package com.campusconnect.teachersportal.application.docente.ports.out;

import com.campusconnect.teachersportal.domain.docente.Docente;

import java.util.Optional;

public interface iDocenteRepository {
    Optional<Docente> findByEmail(String email);
    Optional<Docente> findById(String docenteId);
    void save(Docente docente);
}
