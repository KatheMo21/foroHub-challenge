package com.aluracursos.foroHub.dto;

import com.aluracursos.foroHub.domain.tema.Tema;

import java.time.LocalDateTime;

public record TemaResponseDTO(
    Long id,
    String titulo,
    String mensaje,
    LocalDateTime fechaCreacion,
    String curso,
    String nombreUsuario
) {
    public TemaResponseDTO(Tema tema) {
        this(
            tema.getId(),
            tema.getTitulo(),
            tema.getMensaje(),
            tema.getFechaCreacion(),
            tema.getCurso(),
            tema.getUsuario().getNombre()
        );
    }
}
