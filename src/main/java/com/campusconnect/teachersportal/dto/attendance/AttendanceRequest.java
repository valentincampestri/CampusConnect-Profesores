package com.campusconnect.teachersportal.dto.attendance;

import com.campusconnect.teachersportal.common.enums.EstadoAsistencia;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record AttendanceRequest(
    @NotEmpty @Valid List<AttendanceItemRequest> items
) {
    public record AttendanceItemRequest(
        @NotNull String alumnoId,
        @NotNull EstadoAsistencia estado
    ) {}
}
