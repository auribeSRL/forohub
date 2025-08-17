package foro.hub.challenge.domain.curso;

import foro.hub.challenge.domain.topico.Topico;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "cursos")
@Getter
@Setter
public class Curso {
    @Id
    @GeneratedValue
    private Long id;

    private String nombre;
    private String categoria;

    @OneToMany(mappedBy = "curso", cascade = CascadeType.ALL)
    private java.util.List<Topico> topicos;

}
