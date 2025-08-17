package foro.hub.challenge.domain.topico;

import foro.hub.challenge.domain.curso.CursoDTO;
import foro.hub.challenge.domain.usuario.UsuarioDTO;

import java.time.LocalDateTime;

public record TopicoResponseDTO(
        Long id,
        String titulo,
        String mensaje,
        String status,
        LocalDateTime fechaCreacion,
        UsuarioDTO autor,
        CursoDTO curso
) { }
