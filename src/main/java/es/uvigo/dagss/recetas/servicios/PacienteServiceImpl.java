package es.uvigo.dagss.recetas.servicios;

import es.uvigo.dagss.recetas.excepciones.EntidadNoEncontradaException;

import es.uvigo.dagss.recetas.daos.PacienteDAO;
import es.uvigo.dagss.recetas.daos.CitaDAO;
import es.uvigo.dagss.recetas.daos.RecetaDAO;
import es.uvigo.dagss.recetas.entidades.Cita;
import es.uvigo.dagss.recetas.entidades.Paciente;
import es.uvigo.dagss.recetas.entidades.Receta;
import es.uvigo.dagss.recetas.entidades.EstadoReceta;
import es.uvigo.dagss.recetas.entidades.EstadoCita;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class PacienteServiceImpl implements PacienteService {

    private final PacienteDAO pacienteDAO;
    private final CitaDAO citaDAO;
    private final RecetaDAO recetaDAO;

    // Inyección de los tres DAOs necesarios por constructor
    public PacienteServiceImpl(PacienteDAO pacienteDAO, 
                               CitaDAO citaDAO, 
                               RecetaDAO recetaDAO) {
        this.pacienteDAO = pacienteDAO;
        this.citaDAO = citaDAO;
        this.recetaDAO = recetaDAO;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Paciente> listarTodos() {
        return pacienteDAO.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Paciente> buscarPorId(Long id) {
        return pacienteDAO.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Paciente> buscarPorDni(String dni) {
        return pacienteDAO.findByDni(dni);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Paciente> buscarPorTarjetaSanitaria(String tarjeta) {
        return pacienteDAO.findByNumTarjetaSanitaria(tarjeta);
    }

    @Override
    @Transactional
    public Paciente crear(Paciente paciente) {
        return pacienteDAO.save(paciente);
    }

    @Override
    @Transactional
    public Paciente actualizar(Paciente paciente) {
        return pacienteDAO.save(paciente);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        pacienteDAO.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Cita> consultarMisCitas(Long pacienteId) {
        // 1. Verificamos que el paciente existe
        if (!pacienteDAO.existsById(pacienteId)) {
            throw new EntidadNoEncontradaException("Paciente no encontrado");
        }

        // 2. IMPORTANTE: Filtramos solo por PLANIFICADA
        return citaDAO.findByPacienteIdAndEstadoOrderByFechaDesc(pacienteId, EstadoCita.PLANIFICADA);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Receta> consultarMisRecetas(Long pacienteId) {
        // HU-P4: Lista las recetas que están PLANIFICADAS para el paciente
        if (!pacienteDAO.existsById(pacienteId)) {
            throw new EntidadNoEncontradaException("Paciente no encontrado");
        }
        return recetaDAO.findByPrescripcionPacienteIdAndEstado(pacienteId, EstadoReceta.PLANIFICADA);
    }
}