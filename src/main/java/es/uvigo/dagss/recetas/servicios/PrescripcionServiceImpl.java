package es.uvigo.dagss.recetas.servicios;

import es.uvigo.dagss.recetas.excepciones.EntidadNoEncontradaException;

import es.uvigo.dagss.recetas.daos.MedicamentoDAO;
import es.uvigo.dagss.recetas.daos.PrescripcionDAO;
import es.uvigo.dagss.recetas.daos.RecetaDAO;
import es.uvigo.dagss.recetas.entidades.Prescripcion;
import es.uvigo.dagss.recetas.entidades.Receta;
import es.uvigo.dagss.recetas.entidades.Medicamento;
import es.uvigo.dagss.recetas.entidades.EstadoReceta;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.sql.Date;
import java.util.List;

@Service
public class PrescripcionServiceImpl implements PrescripcionService {

    private final PrescripcionDAO prescripcionDAO;
    private final RecetaDAO recetaDAO;
    private final MedicamentoDAO medicamentoDAO;

    public PrescripcionServiceImpl(PrescripcionDAO prescripcionDAO, RecetaDAO recetaDAO, MedicamentoDAO medicamentoDAO) {
        this.prescripcionDAO = prescripcionDAO;
        this.recetaDAO = recetaDAO;
        this.medicamentoDAO = medicamentoDAO;
    }

    @Override
    @Transactional
    public Prescripcion crear(Prescripcion p) {
        Medicamento medReal = medicamentoDAO.findById(p.getMedicamento().getId())
            .orElseThrow(() -> new EntidadNoEncontradaException("No existe el medicamento con ID: " + p.getMedicamento().getId()));

        Prescripcion nuevaP = prescripcionDAO.save(p);

        LocalDate inicio = convertToLocalDate(p.getFechaInicio());
        LocalDate fin = convertToLocalDate(p.getFechaFin());
        long diasTratamiento = ChronoUnit.DAYS.between(inicio, fin);
        if (diasTratamiento <= 0) diasTratamiento = 1;

        int dosisTotales = (int) (diasTratamiento * p.getDosisDiaria());
        
        int dosisPorCaja = medReal.getNumDosis(); 
        
        if (dosisPorCaja <= 0) dosisPorCaja = 1;

        int numRecetas = (int) Math.ceil((double) dosisTotales / dosisPorCaja);

        LocalDate fechaInicioReceta = inicio;

        for (int i = 0; i < numRecetas; i++) {
            Receta receta = new Receta();
            receta.setPrescripcion(nuevaP);
            receta.setEstado(EstadoReceta.PLANIFICADA);
            
            int duracionCaja = (int) (dosisPorCaja / p.getDosisDiaria());
            
            receta.setFechaInicioValidez(Date.valueOf(fechaInicioReceta));
            
            LocalDate fechaFinReceta = fechaInicioReceta.plusDays(duracionCaja);
            receta.setFechaFinValidez(Date.valueOf(fechaFinReceta));
            
            recetaDAO.save(receta);
            fechaInicioReceta = fechaFinReceta;
        }

        return nuevaP;
    }

    private LocalDate convertToLocalDate(java.util.Date date) {
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Prescripcion> buscarPorPaciente(Long pacienteId) {
        return prescripcionDAO.findByPacienteId(pacienteId);
    }

    @Override
    @Transactional(readOnly = true)
    public Prescripcion buscarPorId(Long id) {
        return prescripcionDAO.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        recetaDAO.deleteByPrescripcionId(id);
        prescripcionDAO.deleteById(id);
    }
}