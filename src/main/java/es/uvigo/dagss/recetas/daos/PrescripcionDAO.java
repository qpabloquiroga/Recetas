package es.uvigo.dagss.recetas.daos;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import es.uvigo.dagss.recetas.entidades.Prescripcion;
import java.util.List;

@Repository
public interface PrescripcionDAO extends JpaRepository<Prescripcion, Long> {

    List<Prescripcion> findByPacienteId(Long pacienteId);
}
