package es.uvigo.dagss.recetas.servicios;

import es.uvigo.dagss.recetas.daos.RecetaDAO;
import es.uvigo.dagss.recetas.entidades.Farmacia;
import es.uvigo.dagss.recetas.entidades.Receta;
import es.uvigo.dagss.recetas.entidades.EstadoReceta;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Date;
import java.util.List;
import es.uvigo.dagss.recetas.excepciones.EntidadNoEncontradaException;
import es.uvigo.dagss.recetas.excepciones.EstadoRecetaInvalidoException;

@Service
public class RecetaServiceImpl implements RecetaService {

    private final RecetaDAO recetaDAO;

    public RecetaServiceImpl(RecetaDAO recetaDAO) {
        this.recetaDAO = recetaDAO;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Receta> buscarRecetasServibles(Long pacienteId) {
        Date hoy = new Date();
        // Filtra por paciente, estado PLANIFICADA y que hoy esté entre inicio y fin de validez
        return recetaDAO.findByPrescripcionPacienteIdAndEstadoAndFechaInicioValidezBeforeAndFechaFinValidezAfter(
            pacienteId, 
            EstadoReceta.PLANIFICADA, 
            hoy, 
            hoy
        );
    }

    @Override
    @Transactional
    public Receta anotarRecetaServida(Long id, Farmacia farmacia) {
        // 1. Buscar la receta
        Receta receta = recetaDAO.findById(id)
                .orElseThrow(() -> new EntidadNoEncontradaException("Receta no encontrada"));

        // 2. Validación: ¿Está en fecha? ¿Está ya servida?
        if (receta.getEstado() != EstadoReceta.PLANIFICADA) {
            throw new EstadoRecetaInvalidoException("La receta con ID " + id + 
                                                " no se puede servir porque su estado es " + receta.getEstado());
        }

        // 3. Actualizar datos
        receta.setEstado(EstadoReceta.SERVIDA);
        receta.setFarmacia(farmacia);
        
        return recetaDAO.save(receta);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Receta> buscarPorPrescripcion(Long prescripcionId) {
        // Método de utilidad para ver el plan completo de una prescripción
        return recetaDAO.findByPrescripcionId(prescripcionId);
    }
}