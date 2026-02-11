package es.uvigo.dagss.recetas.daos;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import es.uvigo.dagss.recetas.entidades.CentroSalud;
import java.util.List;

@Repository
public interface CentroSaludDAO extends JpaRepository<CentroSalud, Long> {

    List<CentroSalud> findByNombreContainingIgnoreCase(String nombre);
}