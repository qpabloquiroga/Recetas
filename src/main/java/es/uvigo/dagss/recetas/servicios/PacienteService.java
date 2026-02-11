package es.uvigo.dagss.recetas.servicios;

import es.uvigo.dagss.recetas.entidades.Cita;
import es.uvigo.dagss.recetas.entidades.Paciente;
import es.uvigo.dagss.recetas.entidades.Receta;
import java.util.List;
import java.util.Optional;

public interface PacienteService {
    // Gestión CRUD
    List<Paciente> listarTodos();
    Optional<Paciente> buscarPorId(Long id);
    Optional<Paciente> buscarPorDni(String dni);
    Optional<Paciente> buscarPorTarjetaSanitaria(String tarjeta);
    Paciente crear(Paciente paciente);
    Paciente actualizar(Paciente paciente);
    void eliminar(Long id);

    // Consultas del paciente (HU-P3 y HU-P4)
    List<Cita> consultarMisCitas(Long pacienteId);
    List<Receta> consultarMisRecetas(Long pacienteId);
}