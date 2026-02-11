package es.uvigo.dagss.recetas.controladores;

import es.uvigo.dagss.recetas.entidades.Cita;
import es.uvigo.dagss.recetas.entidades.Medico;
import es.uvigo.dagss.recetas.servicios.MedicoService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/medicos")
public class MedicoController {

    private final MedicoService medicoService;

    public MedicoController(MedicoService medicoService) {
        this.medicoService = medicoService;
    }

    // HU-M2: Visualización de agenda para un día concreto
    @GetMapping("/{id}/agenda")
    public ResponseEntity<List<Cita>> consultarAgenda(
            @PathVariable Long id,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date fecha) {
        
        List<Cita> agenda = medicoService.visualizarAgenda(id, fecha);
        return ResponseEntity.ok(agenda); 
    }

    // HU-A4: Listar médicos asignados a un centro de salud
    @GetMapping("/centro/{centroId}")
    public ResponseEntity<List<Medico>> listarPorCentro(@PathVariable("centroId") Long centroId) {
        List<Medico> medicos = medicoService.buscarPorCentro(centroId);
        return ResponseEntity.ok(medicos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Medico> obtenerPerfil(@PathVariable("id") Long id) {
        return medicoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Medico> crear(@Valid @RequestBody Medico medico) {
        Medico nuevo = medicoService.crear(medico);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Medico> actualizar(@PathVariable("id") Long id, @Valid @RequestBody Medico medico) {
        medico.setId(id);
        Medico actualizado = medicoService.actualizar(medico);
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable("id") Long id) {
        medicoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}