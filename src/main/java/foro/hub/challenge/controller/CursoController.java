package foro.hub.challenge.controller;

import foro.hub.challenge.domain.curso.Curso;
import foro.hub.challenge.domain.curso.CursoRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/cursos")
public class CursoController {
    private final CursoRepository cursoRepository;
    public CursoController (CursoRepository cursoRepository){
        this.cursoRepository = cursoRepository;
    }
    @GetMapping
    public List<Curso> listarCursos(){
        return cursoRepository.findAll();
    }

    @PostMapping
    public Curso crearCurso(Curso curso){
        return cursoRepository.save(curso);
    }
}
