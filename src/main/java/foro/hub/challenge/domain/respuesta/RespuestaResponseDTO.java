package foro.hub.challenge.domain.respuesta;

import foro.hub.challenge.domain.topico.TopicoDTO;
import foro.hub.challenge.domain.usuario.UsuarioDTO;

import java.time.LocalDateTime;

public record RespuestaResponseDTO(
        Long id,
        String mensaje,
        LocalDateTime fechaCreacion,
        Boolean solucion,
        UsuarioDTO autor,
        TopicoDTO topico
) { }
