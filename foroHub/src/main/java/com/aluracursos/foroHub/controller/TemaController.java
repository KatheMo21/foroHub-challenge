package com.aluracursos.foroHub.controller;

import com.aluracursos.foroHub.domain.tema.Tema;
import com.aluracursos.foroHub.domain.tema.TemaRepository;
import com.aluracursos.foroHub.domain.usuario.Usuario;
import com.aluracursos.foroHub.dto.CrearTemaDTO;
import com.aluracursos.foroHub.dto.TemaResponseDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/temas")
public class TemaController {

    @Autowired
    private TemaRepository temaRepository;

    @GetMapping
    public ResponseEntity<Page<TemaResponseDTO>> listarTemas(
            @PageableDefault(size = 10, sort = "fechaCreacion", direction = Sort.Direction.DESC) 
            Pageable paginacion) {
        
        Page<Tema> temas = temaRepository.findAll(paginacion);
        Page<TemaResponseDTO> temasResponse = temas.map(TemaResponseDTO::new);
        
        return ResponseEntity.ok(temasResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TemaResponseDTO> obtenerTema(@PathVariable Long id) {
        Optional<Tema> tema = temaRepository.findById(id);
        
        if (tema.isPresent()) {
            return ResponseEntity.ok(new TemaResponseDTO(tema.get()));
        }
        
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<TemaResponseDTO> crearTema(
            @RequestBody @Valid CrearTemaDTO crearTemaDTO,
            Authentication authentication) {
        
        try {
            Usuario usuario = (Usuario) authentication.getPrincipal();
            
            Tema nuevoTema = new Tema(
                crearTemaDTO.titulo(),
                crearTemaDTO.mensaje(),
                crearTemaDTO.curso(),
                usuario
            );
            
            Tema temaSalvado = temaRepository.save(nuevoTema);
            
            return ResponseEntity.status(HttpStatus.CREATED)
                .body(new TemaResponseDTO(temaSalvado));
                
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<TemaResponseDTO> actualizarTema(
            @PathVariable Long id,
            @RequestBody @Valid CrearTemaDTO actualizarTemaDTO,
            Authentication authentication) {
        
        try {
            Usuario usuario = (Usuario) authentication.getPrincipal();
            Optional<Tema> temaOptional = temaRepository.findById(id);
            
            if (temaOptional.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            
            Tema tema = temaOptional.get();
            
            // Verificar que el usuario sea el propietario del tema
            if (!tema.getUsuario().getId().equals(usuario.getId())) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
            }
            
            // Actualizar los campos
            tema.setTitulo(actualizarTemaDTO.titulo());
            tema.setMensaje(actualizarTemaDTO.mensaje());
            tema.setCurso(actualizarTemaDTO.curso());
            
            Tema temaActualizado = temaRepository.save(tema);
            
            return ResponseEntity.ok(new TemaResponseDTO(temaActualizado));
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTema(
            @PathVariable Long id,
            Authentication authentication) {
        
        try {
            Usuario usuario = (Usuario) authentication.getPrincipal();
            Optional<Tema> temaOptional = temaRepository.findById(id);
            
            if (temaOptional.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            
            Tema tema = temaOptional.get();
            
            // Verificar que el usuario sea el propietario del tema
            if (!tema.getUsuario().getId().equals(usuario.getId())) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
            }
            
            temaRepository.delete(tema);
            
            return ResponseEntity.noContent().build();
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
