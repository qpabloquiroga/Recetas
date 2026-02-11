package es.uvigo.dagss.recetas.servicios;

import es.uvigo.dagss.recetas.entidades.Usuario;
import java.util.Optional;

public interface UsuarioService {
    // Para HU-C1: Autentica al usuario y devuelve el objeto completo si las credenciales son válidas.
    Usuario autenticar(String login, String password);
    
    // Recupera un usuario por su ID (útil para perfiles)
    Optional<Usuario> buscarPorId(Long id);
    
    // Actualiza la fecha de último acceso tras un login exitoso
    void registrarAcceso(Usuario usuario);
}