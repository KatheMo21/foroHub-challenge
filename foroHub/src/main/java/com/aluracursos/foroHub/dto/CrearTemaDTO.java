package com.aluracursos.foroHub.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CrearTemaDTO(
    @NotBlank
    @Size(max = 200)
    String titulo,
    
    @NotBlank
    String mensaje,
    
    @NotBlank
    @Size(max = 100)
    String curso
) {}
