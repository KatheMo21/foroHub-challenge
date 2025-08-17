package com.aluracursos.foroHub.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegistroDTO(
    @NotBlank
    @Size(max = 100)
    String nombre,
    
    @NotBlank
    @Email
    String email,
    
    @NotBlank
    @Size(min = 6)
    String contrasena
) {}
