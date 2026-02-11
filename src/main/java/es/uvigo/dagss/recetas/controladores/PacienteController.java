package es.uvigo.dagss.recetas.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import es.uvigo.dagss.recetas.entidades.Cita;
import es.uvigo.dagss.recetas.entidades.EstadoReceta;
import es.uvigo.dagss.recetas.servicios.CitaService;
import es.uvigo.dagss.recetas.entidades.Paciente;
import es.uvigo.dagss.recetas.entidades.Receta;
import es.uvigo.dagss.recetas.servicios.PacienteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
public class PacienteController {

    private final PacienteService pacienteService;

    @Autowired
    private CitaService citaService;

    public PacienteController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    // HU-A5: Listar todos los pacientes (para administración)
    @GetMapping
    public ResponseEntity<List<Paciente>> listarTodos() {
        return ResponseEntity.ok(pacienteService.listarTodos());
    }

    // HU-P5: Obtener perfil del paciente
    @GetMapping("/{id}")
    public ResponseEntity<Paciente> obtenerPerfil(@PathVariable Long id) {
        return pacienteService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // HU-P2: El paciente consulta sus citas
    @GetMapping("/{id}/citas")
    public ResponseEntity<List<Cita>> listarCitas(@PathVariable Long id) {
        List<Cita> citas = pacienteService.consultarMisCitas(id); 
        return ResponseEntity.ok(citas);
    }

    // HU-P4: Visualización de plan de recetas
    @GetMapping("/{id}/recetas")
    public ResponseEntity<List<Receta>> consultarMisRecetas(@PathVariable Long id) {
        return ResponseEntity.ok(pacienteService.consultarMisRecetas(id));
    }

    // HU-A5: Alta de nuevo paciente
    @PostMapping
    public ResponseEntity<Paciente> crear(@Valid @RequestBody Paciente paciente) {
        Paciente nuevo = pacienteService.crear(paciente);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    // HU-P5: Actualización de datos personales
    @PutMapping("/{id}")
    public ResponseEntity<Paciente> actualizar(@PathVariable Long id, @Valid @RequestBody Paciente paciente) {
        paciente.setId(id);
        Paciente actualizado = pacienteService.actualizar(paciente);
        return ResponseEntity.ok(actualizado);
    }

    // HU-A5: Baja lógica de paciente
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        pacienteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}