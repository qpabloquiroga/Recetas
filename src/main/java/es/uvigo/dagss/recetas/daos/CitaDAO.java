package es.uvigo.dagss.recetas.daos;

import es.uvigo.dagss.recetas.entidades.Cita;
import es.uvigo.dagss.recetas.entidades.Medico;
import es.uvigo.dagss.recetas.entidades.Paciente;
import es.uvigo.dagss.recetas.entidades.EstadoCita;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Date;
import java.util.List;

@Repository
public interface CitaDAO extends JpaRepository<Cita, Long> {

    List<Cita> findByMedicoIdAndFechaOrderByHoraAsc(Long medicoId, Date fecha);

    List<Cita> findByPacienteIdOrderByFechaDescHoraDesc(Long pacienteId);

    List<Cita> findByPacienteIdAndEstadoOrderByFechaDesc(Long pacienteId, EstadoCita estado);
}