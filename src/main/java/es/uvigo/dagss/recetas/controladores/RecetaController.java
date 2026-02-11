package es.uvigo.dagss.recetas.controladores;

import es.uvigo.dagss.recetas.excepciones.EntidadNoEncontradaException;
import es.uvigo.dagss.recetas.entidades.Farmacia;
import es.uvigo.dagss.recetas.entidades.Receta;
import es.uvigo.dagss.recetas.servicios.RecetaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/recetas")
public class RecetaController {

    private final RecetaService recetaService;

    public RecetaController(RecetaService recetaService) {
        this.recetaService = recetaService;
    }

    @GetMapping("/paciente/{pacienteId}/servibles")
    public ResponseEntity<List<Receta>> listarRecetasServibles(@PathVariable Long pacienteId) {
        List<Receta> servibles = recetaService.buscarRecetasServibles(pacienteId);
        return ResponseEntity.ok(servibles);
    }

    @GetMapping("/paciente/{pacienteId}")
    public ResponseEntity<List<Receta>> listarTodasDePaciente(@PathVariable Long pacienteId) {
        List<Receta> todas = recetaService.buscarPorPrescripcion(pacienteId); // O método equivalente en servicio
        return ResponseEntity.ok(todas);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Receta> servirReceta(@PathVariable Long id, @RequestBody Farmacia farmacia) {
        try {
            Receta servida = recetaService.anotarRecetaServida(id, farmacia);
            return ResponseEntity.ok(servida);
        } catch (EntidadNoEncontradaException e) {
            return ResponseEntity.notFound().build();
        }
    }
}