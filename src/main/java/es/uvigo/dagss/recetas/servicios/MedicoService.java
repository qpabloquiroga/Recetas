package es.uvigo.dagss.recetas.servicios;

import es.uvigo.dagss.recetas.entidades.Cita;
import es.uvigo.dagss.recetas.entidades.Medico;
import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface MedicoService {
    // Soporte para HU-M2. Visualización de agenda.
    List<Cita> visualizarAgenda(Long medicoId, Date fecha);
    
    List<Medico> buscarPorCentro(Long centroId);
    
    Medico crear(Medico medico);
    
    Medico actualizar(Medico medico);
    
    Optional<Medico> buscarPorId(Long id);
    
    void eliminar(Long id);
}