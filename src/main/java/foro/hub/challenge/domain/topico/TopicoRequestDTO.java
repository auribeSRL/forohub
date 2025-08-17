package foro.hub.challenge.domain.topico;

public record TopicoRequestDTO(
        String titulo,
        String mensaje,
        Long cursoId
) { }
