package foro.hub.challenge.controller;

import foro.hub.challenge.domain.respuesta.Respuesta;
import foro.hub.challenge.domain.respuesta.RespuestaRepository;
import foro.hub.challenge.domain.respuesta.RespuestaRequestDTO;
import foro.hub.challenge.domain.respuesta.RespuestaResponseDTO;
import foro.hub.challenge.domain.topico.TopicoDTO;
import foro.hub.challenge.domain.topico.TopicoRepository;
import foro.hub.challenge.domain.usuario.Usuario;
import foro.hub.challenge.domain.usuario.UsuarioDTO;
import foro.hub.challenge.domain.usuario.UsuarioRepository;
import foro.hub.challenge.infra.security.TokenService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/respuestas")
public class RespuestaController {

    private final RespuestaRepository respuestaRepository;
    private final TopicoRepository topicoRepository;
    private final UsuarioRepository usuarioRepository;
    private final TokenService tokenService;

    public RespuestaController(RespuestaRepository respuestaRepository,
                               TopicoRepository topicoRepository,
                               UsuarioRepository usuarioRepository,
                               TokenService tokenService) {
        this.respuestaRepository = respuestaRepository;
        this.topicoRepository = topicoRepository;
        this.usuarioRepository = usuarioRepository;
        this.tokenService = tokenService;
    }
    @GetMapping
    public List<RespuestaResponseDTO> listarRespuestas() {
        return respuestaRepository.findAll().stream().map(respuesta ->
                new RespuestaResponseDTO(
                        respuesta.getId(),
                        respuesta.getMensaje(),
                        respuesta.getFechaCreacion(),
                        respuesta.getSolucion(),
                        new UsuarioDTO(
                                respuesta.getAutor().getId(),
                                respuesta.getAutor().getNombre(),
                                respuesta.getAutor().getCorreoElectronico()
                        ),
                        new TopicoDTO(
                                respuesta.getTopico().getId(),
                                respuesta.getTopico().getTitulo()
                        )
                )
        ).toList();
    }
    @PostMapping("/{topicoId}")
    public RespuestaResponseDTO crearRespuesta(@PathVariable Long topicoId,
                                               @RequestBody RespuestaRequestDTO respuestaRequest,
                                               @RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        String correo = tokenService.getSubject(token);
        Usuario autor = usuarioRepository.findByCorreoElectronico(correo)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        var topico = topicoRepository.findById(topicoId)
                .orElseThrow(() -> new RuntimeException("Tópico no encontrado"));

        Respuesta respuesta = new Respuesta();
        respuesta.setMensaje(respuestaRequest.mensaje());
        respuesta.setSolucion(respuestaRequest.solucion());
        respuesta.setAutor(autor);
        respuesta.setTopico(topico);

        Respuesta respuestaGuardada = respuestaRepository.save(respuesta);

        return new RespuestaResponseDTO(
                respuestaGuardada.getId(),
                respuestaGuardada.getMensaje(),
                respuestaGuardada.getFechaCreacion(),
                respuestaGuardada.getSolucion(),
                new UsuarioDTO(
                        autor.getId(),
                        autor.getNombre(),
                        autor.getCorreoElectronico()
                ),
                new TopicoDTO(
                        topico.getId(),
                        topico.getTitulo()
                )
        );
    }
}
