package foro.hub.challenge.controller;

import foro.hub.challenge.domain.curso.Curso;
import foro.hub.challenge.domain.curso.CursoDTO;
import foro.hub.challenge.domain.curso.CursoRepository;
import foro.hub.challenge.domain.topico.Topico;
import foro.hub.challenge.domain.topico.TopicoRepository;
import foro.hub.challenge.domain.topico.TopicoRequestDTO;
import foro.hub.challenge.domain.topico.TopicoResponseDTO;
import foro.hub.challenge.domain.usuario.Usuario;
import foro.hub.challenge.domain.usuario.UsuarioDTO;
import foro.hub.challenge.domain.usuario.UsuarioRepository;
import foro.hub.challenge.infra.security.TokenService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import foro.hub.challenge.domain.topico.Status;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    private final TopicoRepository topicoRepository;
    private final UsuarioRepository usuarioRepository;
    private final TokenService tokenService;
    private final CursoRepository cursoRepository;

    public TopicoController(TopicoRepository topicoRepository,
                            UsuarioRepository usuarioRepository,
                            CursoRepository cursoRepository,
                            TokenService tokenService) {
        this.topicoRepository = topicoRepository;
        this.usuarioRepository = usuarioRepository;
        this.cursoRepository = cursoRepository;
        this.tokenService = tokenService;
    }
    @GetMapping
    public List<TopicoResponseDTO> listarTopicos() {
        return topicoRepository.findAll().stream().map(topico ->
                new TopicoResponseDTO(
                        topico.getId(),
                        topico.getTitulo(),
                        topico.getMensaje(),
                        topico.getStatus().name(),
                        topico.getFechaCreacion(),
                        new UsuarioDTO(
                                topico.getAutor().getId(),
                                topico.getAutor().getNombre(),
                                topico.getAutor().getCorreoElectronico()
                        ),
                        new CursoDTO(
                                topico.getCurso().getId(),
                                topico.getCurso().getNombre(),
                                topico.getCurso().getCategoria()
                        )
                )
        ).toList();
    }
    @PostMapping
    public TopicoResponseDTO crearTopico(@RequestBody TopicoRequestDTO topicoRequest,
                                         @RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        String correo = tokenService.getSubject(token);

        Usuario autor = usuarioRepository.findByCorreoElectronico(correo)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Curso curso = cursoRepository.findById(topicoRequest.cursoId())
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));

        Topico topico = new Topico();
        topico.setTitulo(topicoRequest.titulo());
        topico.setMensaje(topicoRequest.mensaje());
        topico.setAutor(autor);
        topico.setCurso(curso);
        topico.setStatus(Status.ABIERTO);

        Topico topicoGuardado = topicoRepository.save(topico);

        return new TopicoResponseDTO(
                topicoGuardado.getId(),
                topicoGuardado.getTitulo(),
                topicoGuardado.getMensaje(),
                topicoGuardado.getStatus().name(),
                topicoGuardado.getFechaCreacion(),
                new UsuarioDTO(
                        autor.getId(),
                        autor.getNombre(),
                        autor.getCorreoElectronico()
                ),
                new CursoDTO(
                        curso.getId(),
                        curso.getNombre(),
                        curso.getCategoria()
                )
        );
    }
    @PutMapping("/{id}")
    public TopicoResponseDTO actualizarTopico(@PathVariable Long id,
                                              @RequestBody TopicoRequestDTO topicoRequest,
                                              @RequestHeader("Authorization") String authHeader) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tópico no encontrado"));

        topico.setTitulo(topicoRequest.titulo());
        topico.setMensaje(topicoRequest.mensaje());
        Curso curso = cursoRepository.findById(topicoRequest.cursoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso no encontrado"));
        topico.setCurso(curso);

        Topico actualizado = topicoRepository.save(topico);

        return new TopicoResponseDTO(
                actualizado.getId(),
                actualizado.getTitulo(),
                actualizado.getMensaje(),
                actualizado.getStatus().name(),
                actualizado.getFechaCreacion(),
                new UsuarioDTO(
                        actualizado.getAutor().getId(),
                        actualizado.getAutor().getNombre(),
                        actualizado.getAutor().getCorreoElectronico()
                ),
                new CursoDTO(
                        actualizado.getCurso().getId(),
                        actualizado.getCurso().getNombre(),
                        actualizado.getCurso().getCategoria()
                )
        );
    }
    @DeleteMapping("/{id}")
    public void eliminarTopico(@PathVariable Long id) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tópico no encontrado"));

        topicoRepository.delete(topico);
    }

}