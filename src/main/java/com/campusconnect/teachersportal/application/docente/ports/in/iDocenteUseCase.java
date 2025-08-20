package com.campusconnect.teachersportal.application.docente.ports.in;

import com.campusconnect.teachersportal.domain.docente.Docente;

import java.util.Optional;

public interface iDocenteUseCase {
    Optional<Docente> findByEmail(String email);
    Optional<Docente> findById(String docenteId);
}
