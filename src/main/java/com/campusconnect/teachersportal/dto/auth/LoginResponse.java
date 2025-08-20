package com.campusconnect.teachersportal.dto.auth;

import com.campusconnect.teachersportal.common.enums.Role;

public record LoginResponse(
    String token,
    Role role,
    String docenteId
) {}
