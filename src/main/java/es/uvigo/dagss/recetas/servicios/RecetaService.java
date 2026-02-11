package es.uvigo.dagss.recetas.servicios;

import es.uvigo.dagss.recetas.entidades.Farmacia;
import es.uvigo.dagss.recetas.entidades.Receta;
import java.util.List;

public interface RecetaService {
    // Soporte para HU-P4: Visualización de planes de recetas.
    List<Receta> buscarRecetasServibles(Long pacienteId);
    
    // Cambia el estado a SERVIDA y vincula la farmacia
    Receta anotarRecetaServida(Long idReceta, Farmacia farmacia);
    
    List<Receta> buscarPorPrescripcion(Long prescripcionId);
}