package com.campusconnect.teachersportal.adapters.in.web.attendance;

import com.campusconnect.teachersportal.application.attendance.ports.in.iAttendanceUseCase;
import com.campusconnect.teachersportal.domain.attendance.AsistenciaPorFecha;
import com.campusconnect.teachersportal.dto.attendance.AttendanceRequest;
import com.campusconnect.teachersportal.dto.attendance.AttendanceResponse;
import com.campusconnect.teachersportal.dto.attendance.AttendanceSummaryResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/teaching/courses/{courseId}/attendance")
@Tag(name = "Attendance", description = "Attendance management endpoints")
@SecurityRequirement(name = "bearerAuth")
public class AttendanceController {

    private final iAttendanceUseCase attendanceUseCase;

    public AttendanceController(iAttendanceUseCase attendanceUseCase) {
        this.attendanceUseCase = attendanceUseCase;
    }

    @GetMapping("/{fecha}")
    @Operation(summary = "Get attendance by date", description = "Get attendance record for a specific date")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Attendance retrieved successfully"),
        @ApiResponse(responseCode = "403", description = "Teacher not assigned to this course"),
        @ApiResponse(responseCode = "404", description = "Course not found")
    })
    public ResponseEntity<AttendanceResponse> getAttendance(
            @Parameter(description = "Course ID") @PathVariable String courseId,
            @Parameter(description = "Date (YYYY-MM-DD)") @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
            Authentication auth) {
        
        String docenteId = auth.getName();
        Optional<AsistenciaPorFecha> attendance = attendanceUseCase.getAttendanceByDate(courseId, fecha);
        
        AttendanceResponse response = attendance
            .map(this::mapToResponse)
            .orElse(new AttendanceResponse(courseId, fecha, List.of()));
        
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{fecha}")
    @Operation(summary = "Update attendance", description = "Update attendance record for a specific date")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Attendance updated successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid attendance data"),
        @ApiResponse(responseCode = "403", description = "Teacher not assigned to this course")
    })
    public ResponseEntity<AttendanceResponse> updateAttendance(
            @Parameter(description = "Course ID") @PathVariable String courseId,
            @Parameter(description = "Date (YYYY-MM-DD)") @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
            @Valid @RequestBody AttendanceRequest request,
            Authentication auth) {
        
        String docenteId = auth.getName();
        List<AsistenciaPorFecha.AttendanceItem> items = request.items().stream()
            .map(item -> new AsistenciaPorFecha.AttendanceItem(item.alumnoId(), item.estado()))
            .collect(Collectors.toList());
        
        attendanceUseCase.updateAttendance(courseId, fecha, items, docenteId);
        
        Optional<AsistenciaPorFecha> updatedAttendance = attendanceUseCase.getAttendanceByDate(courseId, fecha);
        AttendanceResponse response = updatedAttendance
            .map(this::mapToResponse)
            .orElse(new AttendanceResponse(courseId, fecha, items.stream()
                .map(item -> new AttendanceResponse.AttendanceItemResponse(item.alumnoId(), item.estado()))
                .collect(Collectors.toList())));
        
        return ResponseEntity.ok(response);
    }

    @GetMapping("/summary")
    @Operation(summary = "Get attendance summary", description = "Get attendance summary for the course")
    @ApiResponse(responseCode = "200", description = "Attendance summary retrieved successfully")
    public ResponseEntity<AttendanceSummaryResponse> getAttendanceSummary(
            @Parameter(description = "Course ID") @PathVariable String courseId,
            Authentication auth) {
        
        List<AsistenciaPorFecha> attendanceList = attendanceUseCase.getAttendanceSummary(courseId);
        
        // Map to response (simplified for now)
        AttendanceSummaryResponse response = new AttendanceSummaryResponse(
            courseId,
            attendanceList.stream()
                .map(attendance -> new AttendanceSummaryResponse.AttendanceRecord(
                    attendance.fecha(),
                    attendance.items().size(),
                    (int) attendance.items().stream().filter(item -> item.estado().name().equals("P")).count(),
                    (int) attendance.items().stream().filter(item -> item.estado().name().equals("A")).count()
                ))
                .collect(Collectors.toList()),
            new AttendanceSummaryResponse.AttendanceTotals(
                attendanceList.size(),
                attendanceList.stream().mapToInt(a -> a.items().size()).sum(),
                attendanceList.stream().mapToInt(a -> (int) a.items().stream().filter(item -> item.estado().name().equals("P")).count()).sum(),
                attendanceList.stream().mapToInt(a -> (int) a.items().stream().filter(item -> item.estado().name().equals("A")).count()).sum()
            )
        );
        
        return ResponseEntity.ok(response);
    }
    
    private AttendanceResponse mapToResponse(AsistenciaPorFecha attendance) {
        return new AttendanceResponse(
            attendance.cursoId(),
            attendance.fecha(),
            attendance.items().stream()
                .map(item -> new AttendanceResponse.AttendanceItemResponse(item.alumnoId(), item.estado()))
                .collect(Collectors.toList())
        );
    }
}
