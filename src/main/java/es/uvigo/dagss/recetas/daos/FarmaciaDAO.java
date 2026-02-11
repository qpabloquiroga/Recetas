package es.uvigo.dagss.recetas.daos;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import es.uvigo.dagss.recetas.entidades.Farmacia;
import java.util.List;
import java.util.Optional;

@Repository
public interface FarmaciaDAO extends JpaRepository<Farmacia, Long> {

    List<Farmacia> findByNombreEstablecimientoContainingIgnoreCaseOrDireccionLocalidadContainingIgnoreCase(String nombre, String localidad);

    Optional<Farmacia> findByLogin(String login);
}