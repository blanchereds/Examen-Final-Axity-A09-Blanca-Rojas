package com.axity.rentavehiculos.controller;

import com.axity.rentavehiculos.dto.SolicitudLogin;
import com.axity.rentavehiculos.entity.Empleado;
import com.axity.rentavehiculos.repository.EmpleadoRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final EmpleadoRepository empleados;
    private final PasswordEncoder passwordEncoder;
    private final JwtEncoder jwtEncoder;

    public AuthController(EmpleadoRepository empleados,
                          PasswordEncoder passwordEncoder,
                          JwtEncoder jwtEncoder) {
        this.empleados = empleados;
        this.passwordEncoder = passwordEncoder;
        this.jwtEncoder = jwtEncoder;
    }

    @PostMapping("/login")
    public Map<String, String> iniciarSesion(
            @Valid @RequestBody SolicitudLogin datos) {

        Empleado empleado = empleados
            .findByNumeroEmpleado(datos.numeroEmpleado())
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.UNAUTHORIZED, "Credenciales incorrectas"));

        if (!passwordEncoder.matches(
                datos.password(), empleado.getPasswordHash())) {
            throw new ResponseStatusException(
                HttpStatus.UNAUTHORIZED, "Credenciales incorrectas");
        }

        Instant ahora = Instant.now();

        JwtClaimsSet claims = JwtClaimsSet.builder()
            .issuer("renta-vehiculos")
            .subject(empleado.getNumeroEmpleado())
            .issuedAt(ahora)
            .expiresAt(ahora.plusSeconds(7200))
            .claim("roles", List.of("EMPLOYEE"))
            .build();

        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();

        String token = jwtEncoder.encode(
            JwtEncoderParameters.from(header, claims)
        ).getTokenValue();

        return Map.of(
            "token", token,
            "nombreCompleto", empleado.getNombreCompleto(),
            "rol", "EMPLOYEE"
        );
    }
}