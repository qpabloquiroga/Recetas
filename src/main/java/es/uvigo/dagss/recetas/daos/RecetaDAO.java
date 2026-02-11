package es.uvigo.dagss.recetas.daos;

import es.uvigo.dagss.recetas.entidades.EstadoReceta;
import es.uvigo.dagss.recetas.entidades.Receta;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;
import java.util.Date;
import java.util.List;

@Repository
public interface RecetaDAO extends JpaRepository<Receta, Long> {

    // NUEVO: Para que buscarPorPrescripcion(prescripcionId) en el Service funcione
    List<Receta> findByPrescripcionId(Long prescripcionId);

    // Para HU-P4: Ver recetas pendientes de un paciente
    List<Receta> findByPrescripcionPacienteIdAndEstado(Long pacienteId, EstadoReceta estado);
    
    // Para HU-F2: Buscar recetas que el farmacéutico puede servir hoy
    List<Receta> findByPrescripcionPacienteIdAndEstadoAndFechaInicioValidezBeforeAndFechaFinValidezAfter(
        Long pacienteId, EstadoReceta estado, Date fechaActualRef1, Date fechaActualRef2);
    
    @Modifying
    @Transactional
    void deleteByPrescripcionId(Long prescripcionId);
}