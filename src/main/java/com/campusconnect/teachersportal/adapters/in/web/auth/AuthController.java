package com.campusconnect.teachersportal.adapters.in.web.auth;

import com.campusconnect.teachersportal.application.docente.ports.in.iDocenteUseCase;
import com.campusconnect.teachersportal.auth.service.JwtService;
import com.campusconnect.teachersportal.common.errors.ErrorCodes;
import com.campusconnect.teachersportal.common.exceptions.BusinessException;
import com.campusconnect.teachersportal.domain.docente.Docente;
import com.campusconnect.teachersportal.dto.auth.LoginRequest;
import com.campusconnect.teachersportal.dto.auth.LoginResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/auth")
@Tag(name = "Authentication", description = "Authentication endpoints")
public class AuthController {

    private final iDocenteUseCase docenteUseCase;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public AuthController(iDocenteUseCase docenteUseCase, JwtService jwtService, PasswordEncoder passwordEncoder) {
        this.docenteUseCase = docenteUseCase;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    @Operation(summary = "Login", description = "Authenticate teacher and get JWT token")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Login successful"),
        @ApiResponse(responseCode = "401", description = "Invalid credentials")
    })
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        Optional<Docente> docenteOpt = docenteUseCase.findByEmail(request.email());
        
        if (docenteOpt.isEmpty() || !passwordEncoder.matches(request.password(), docenteOpt.get().password())) {
            throw new BusinessException(ErrorCodes.UNAUTHORIZED, "Invalid credentials");
        }
        
        Docente docente = docenteOpt.get();
        String token = jwtService.generateToken(docente.docenteId(), docente.role());
        
        return ResponseEntity.ok(new LoginResponse(token, docente.role(), docente.docenteId()));
    }

    @PostMapping("/logout")
    @Operation(summary = "Logout", description = "Logout teacher (client-side token removal)")
    @ApiResponse(responseCode = "200", description = "Logout successful")
    public ResponseEntity<Void> logout() {
        // JWT is stateless, so logout is handled client-side
        return ResponseEntity.ok().build();
    }
}
