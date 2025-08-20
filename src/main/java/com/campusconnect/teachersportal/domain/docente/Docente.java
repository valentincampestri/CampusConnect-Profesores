package com.campusconnect.teachersportal.domain.docente;

import com.campusconnect.teachersportal.common.enums.Role;

public record Docente(
    String docenteId,
    String email,
    String password,
    String nombre,
    Role role
) {}
