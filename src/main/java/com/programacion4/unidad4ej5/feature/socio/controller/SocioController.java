package com.programacion4.unidad4ej5.feature.socio.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.programacion4.unidad4ej5.feature.socio.dtos.request.SocioCreateDTO;
import com.programacion4.unidad4ej5.feature.socio.dtos.response.SocioResponseDTO;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")

public class SocioController {

    @PostMapping("/nuevoSocio")
    public ResponseEntity<SocioResponseDTO> crearSocio(@Valid @RequestBody SocioCreateDTO socio) {
        SocioResponseDTO socioResponse = new SocioResponseDTO();
        socioResponse.setNombre(socio.getNombre());
        socioResponse.setApellido(socio.getApellido());
        socioResponse.setEmail(socio.getEmail());
        socioResponse.setDni(socio.getDni());
        socioResponse.setFechaNacimiento(socio.getFechaNacimiento());
        socioResponse.setTelefono(socio.getTelefono());

        return ResponseEntity.status(HttpStatus.CREATED).body(socioResponse);
        
    }

}