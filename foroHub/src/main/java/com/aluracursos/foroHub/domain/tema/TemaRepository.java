package com.aluracursos.foroHub.domain.tema;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TemaRepository extends JpaRepository<Tema, Long> {
    
    // Buscar temas por curso
    List<Tema> findByCursoContainingIgnoreCase(String curso);
    
    // Buscar temas por título
    List<Tema> findByTituloContainingIgnoreCase(String titulo);
    
    // Buscar temas por usuario
    List<Tema> findByUsuarioId(Long usuarioId);
    
    // Paginación de todos los temas ordenados por fecha de creación descendente
    Page<Tema> findAllByOrderByFechaCreacionDesc(Pageable pageable);
    
    // Verificar si existe un tema con el mismo título y mensaje
    @Query("SELECT COUNT(t) > 0 FROM Tema t WHERE t.titulo = :titulo AND t.mensaje = :mensaje")
    boolean existsByTituloAndMensaje(@Param("titulo") String titulo, @Param("mensaje") String mensaje);
}
