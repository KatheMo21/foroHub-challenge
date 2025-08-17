package com.aluracursos.foroHub.dto;

public record TokenDTO(
    String token,
    String tipo,
    Long expiracion
) {}
