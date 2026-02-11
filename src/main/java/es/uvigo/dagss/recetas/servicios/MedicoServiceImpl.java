package es.uvigo.dagss.recetas.servicios;

import es.uvigo.dagss.recetas.excepciones.EntidadNoEncontradaException;
import es.uvigo.dagss.recetas.daos.MedicoDAO;
import es.uvigo.dagss.recetas.daos.CitaDAO;
import es.uvigo.dagss.recetas.entidades.Cita;
import es.uvigo.dagss.recetas.entidades.Medico;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class MedicoServiceImpl implements MedicoService {

    private final MedicoDAO medicoDAO;
    private final CitaDAO citaDAO;

    public MedicoServiceImpl(MedicoDAO medicoDAO, CitaDAO citaDAO) {
        this.medicoDAO = medicoDAO;
        this.citaDAO = citaDAO;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Cita> visualizarAgenda(Long medicoId, Date fecha) {
        // 1. Validamos si el médico existe en la base de datos
        if (!medicoDAO.existsById(medicoId)) {
            // Al lanzar esto, Spring enviará automáticamente un 404 gracias a la anotación @ResponseStatus
            throw new EntidadNoEncontradaException("Médico no encontrado con ID: " + medicoId);
        }

        // 2. Si existe, buscamos su agenda (aunque la lista de citas esté vacía, el médico sí existe)
        return citaDAO.findByMedicoIdAndFechaOrderByHoraAsc(medicoId, fecha);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Medico> buscarPorCentro(Long centroId) {
        return medicoDAO.findByCentroSaludId(centroId);
    }

    @Override
    @Transactional
    public Medico crear(Medico medico) {
        return medicoDAO.save(medico);
    }

    @Override
    @Transactional
    public Medico actualizar(Medico medico) {
        return medicoDAO.save(medico);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Medico> buscarPorId(Long id) {
        return medicoDAO.findById(id);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        medicoDAO.deleteById(id);
    }
}