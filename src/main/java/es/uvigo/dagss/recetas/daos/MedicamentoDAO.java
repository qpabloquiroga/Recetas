package es.uvigo.dagss.recetas.daos;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import es.uvigo.dagss.recetas.entidades.Medicamento;
import java.util.List;

@Repository
public interface MedicamentoDAO extends JpaRepository<Medicamento, Long> {

    List<Medicamento> findByNombreContainingIgnoreCaseOrPrincipioActivoContainingIgnoreCase(String nombre, String principio);
}