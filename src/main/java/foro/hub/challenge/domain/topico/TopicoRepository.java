package foro.hub.challenge.domain.topico;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.regex.Matcher;

@Repository
public interface TopicoRepository extends JpaRepository<Topico, Long> {

}
