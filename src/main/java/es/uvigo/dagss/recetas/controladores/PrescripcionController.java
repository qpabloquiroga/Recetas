package es.uvigo.dagss.recetas.controladores;

import es.uvigo.dagss.recetas.entidades.Prescripcion;
import es.uvigo.dagss.recetas.servicios.PrescripcionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/prescripciones")
public class PrescripcionController {

    private final PrescripcionService prescripcionService;

    public PrescripcionController(PrescripcionService prescripcionService) {
        this.prescripcionService = prescripcionService;
    }

    @PostMapping
    public ResponseEntity<Prescripcion> crear(@Valid @RequestBody Prescripcion prescripcion) {
        Prescripcion nueva = prescripcionService.crear(prescripcion);
        return new ResponseEntity<>(nueva, HttpStatus.CREATED);
    }

    @GetMapping("/paciente/{id}")
    public ResponseEntity<List<Prescripcion>> listarPorPaciente(@PathVariable("id") Long id) {
        List<Prescripcion> lista = prescripcionService.buscarPorPaciente(id);
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Prescripcion> buscar(@PathVariable("id") Long id) {
        Prescripcion p = prescripcionService.buscarPorId(id);
        if (p != null) {
            return ResponseEntity.ok(p);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable("id") Long id) {
        prescripcionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}