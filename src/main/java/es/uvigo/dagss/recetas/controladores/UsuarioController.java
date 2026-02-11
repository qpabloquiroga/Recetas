package es.uvigo.dagss.recetas.controladores;

import es.uvigo.dagss.recetas.entidades.Usuario;
import es.uvigo.dagss.recetas.servicios.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios") // URL base: http://localhost:8080/api/usuarios
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // HU-C1
    @PostMapping("/login")
    public ResponseEntity<Usuario> login(@RequestParam String login, @RequestParam String password) {
        Usuario usuario = usuarioService.autenticar(login, password);
        return ResponseEntity.ok(usuario);
    }
}