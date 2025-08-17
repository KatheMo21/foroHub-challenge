package com.aluracursos.foroHub.controller;

import com.aluracursos.foroHub.domain.usuario.Rol;
import com.aluracursos.foroHub.domain.usuario.Usuario;
import com.aluracursos.foroHub.domain.usuario.UsuarioRepository;
import com.aluracursos.foroHub.dto.LoginDTO;
import com.aluracursos.foroHub.dto.RegistroDTO;
import com.aluracursos.foroHub.dto.TokenDTO;
import com.aluracursos.foroHub.infra.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<TokenDTO> login(@RequestBody @Valid LoginDTO loginDTO) {
        try {
            var authToken = new UsernamePasswordAuthenticationToken(
                loginDTO.email(), 
                loginDTO.contrasena()
            );
            
            Authentication authentication = authenticationManager.authenticate(authToken);
            Usuario usuario = (Usuario) authentication.getPrincipal();
            
            String token = tokenService.generarToken(usuario);
            
            return ResponseEntity.ok(new TokenDTO(token, "Bearer", 3600000L));
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    @PostMapping("/registro")
    public ResponseEntity<?> registro(@RequestBody @Valid RegistroDTO registroDTO) {
        try {
            // Verificar si el email ya existe
            if (usuarioRepository.existsByEmail(registroDTO.email())) {
                return ResponseEntity.badRequest()
                    .body("El email ya está registrado");
            }

            // Crear nuevo usuario
            Usuario nuevoUsuario = new Usuario(
                registroDTO.nombre(),
                registroDTO.email(),
                passwordEncoder.encode(registroDTO.contrasena()),
                Rol.USER
            );

            usuarioRepository.save(nuevoUsuario);

            return ResponseEntity.status(HttpStatus.CREATED)
                .body("Usuario registrado exitosamente");
                
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error al registrar usuario");
        }
    }
}
