package foro.hub.challenge.domain.usuario;

public record UsuarioDTO(
        Long id,
        String nombre,
        String correoElectronico
) { }