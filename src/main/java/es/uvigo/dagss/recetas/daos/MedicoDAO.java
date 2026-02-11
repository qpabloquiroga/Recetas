package es.uvigo.dagss.recetas.daos;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import es.uvigo.dagss.recetas.entidades.Medico;
import java.util.List;
import java.util.Optional;

@Repository
public interface MedicoDAO extends JpaRepository<Medico, Long> {
    Optional<Medico> findByLogin(String login);

    List<Medico> findByCentroSaludId(Long centroId);
}