package es.uvigo.dagss.recetas.servicios;

import es.uvigo.dagss.recetas.entidades.Cita;
import java.util.Date;
import java.util.List;

public interface CitaService {
    // HU-P3: Crear cita
    Cita crearCita(Cita cita);

    // Para apoyar a la HU-M2 (Agenda)
    List<Cita> consultarCitasPorMedicoYFecha(Long medicoId, Date fecha);

    List<Cita> consultarCitasPorPaciente(Long pacienteId);
}