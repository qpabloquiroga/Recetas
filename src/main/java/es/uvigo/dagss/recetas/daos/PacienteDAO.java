package es.uvigo.dagss.recetas.daos;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import es.uvigo.dagss.recetas.entidades.Paciente;
import java.util.Optional;

@Repository
public interface PacienteDAO extends JpaRepository<Paciente, Long> {
    Optional<Paciente> findByLogin(String login);

    Optional<Paciente> findByNumTarjetaSanitaria(String numTarjeta);

    Optional<Paciente> findByDni(String dni);
}