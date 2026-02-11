package es.uvigo.dagss.recetas.servicios;

import es.uvigo.dagss.recetas.entidades.Prescripcion;
import java.util.List;

public interface PrescripcionService {
    // Soporte para HU-M4 y HU-M5. Genera automáticamente las recetas asociadas
    // a la nueva prescripción.
    Prescripcion crear(Prescripcion prescripcion);
    
    List<Prescripcion> buscarPorPaciente(Long pacienteId);
    
    Prescripcion buscarPorId(Long id);
    
    void eliminar(Long id);
}