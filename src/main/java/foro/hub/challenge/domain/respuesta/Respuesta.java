package foro.hub.challenge.domain.respuesta;

import foro.hub.challenge.domain.topico.Topico;
import foro.hub.challenge.domain.usuario.Usuario;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "respuestas")
@Getter
@Setter
public class Respuesta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String mensaje;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion = LocalDateTime.now();

    private Boolean solucion = false;

    @ManyToOne
    @JoinColumn(name = "autor_id")
    private Usuario autor;

    @ManyToOne
    @JoinColumn(name = "topico_id")
    private Topico topico;

    // Manually added setter for autor since Lombok's @Setter isn't working as expected
    public void setAutor(Usuario autor) {
        this.autor = autor;
    }
    
    // Manually added setter for topico since Lombok's @Setter isn't working as expected
    public void setTopico(Topico topico) {
        this.topico = topico;
    }
}
