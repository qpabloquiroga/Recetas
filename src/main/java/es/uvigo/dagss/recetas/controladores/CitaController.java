package es.uvigo.dagss.recetas.controladores;

import es.uvigo.dagss.recetas.entidades.Cita;
import es.uvigo.dagss.recetas.servicios.CitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/citas")
public class CitaController {

    @Autowired
    private CitaService citaService;

    // HU-P3: Crear una nueva cita
    @PostMapping
    public ResponseEntity<Cita> crearCita(@RequestBody Cita cita) {
        // Si el médico o paciente no existen, el servicio lanzará la excepción
        // y Spring devolverá automáticamente un 404 al cliente.
        Cita nuevaCita = citaService.crearCita(cita);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaCita);
    }
}