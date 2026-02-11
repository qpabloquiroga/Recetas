package es.uvigo.dagss.recetas.servicios;

import es.uvigo.dagss.recetas.daos.CitaDAO;
import es.uvigo.dagss.recetas.daos.MedicoDAO;
import es.uvigo.dagss.recetas.daos.PacienteDAO;
import es.uvigo.dagss.recetas.entidades.Cita;
import es.uvigo.dagss.recetas.excepciones.EntidadNoEncontradaException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class CitaServiceImpl implements CitaService {

    @Autowired
    private CitaDAO citaDAO;

    @Autowired
    private MedicoDAO medicoDAO;

    @Autowired
    private PacienteDAO pacienteDAO;

    @Override
    @Transactional
    public Cita crearCita(Cita cita) {
        if (!medicoDAO.existsById(cita.getMedico().getId())) {
            throw new EntidadNoEncontradaException("Médico no encontrado");
        }
        
        if (!pacienteDAO.existsById(cita.getPaciente().getId())) {
            throw new EntidadNoEncontradaException("Paciente no encontrado");
        }

        return citaDAO.save(cita);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Cita> consultarCitasPorMedicoYFecha(Long medicoId, Date fecha) {
        return citaDAO.findByMedicoIdAndFechaOrderByHoraAsc(medicoId, fecha);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Cita> consultarCitasPorPaciente(Long pacienteId) {
        // Validamos si el paciente existe para evitar el 500 y dar un 404
        if (!pacienteDAO.existsById(pacienteId)) {
            throw new EntidadNoEncontradaException("Paciente no encontrado");
        }
        return citaDAO.findByPacienteIdOrderByFechaDescHoraDesc(pacienteId);
    }
}