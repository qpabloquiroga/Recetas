package es.uvigo.dagss.recetas.servicios;

import es.uvigo.dagss.recetas.daos.UsuarioDAO;
import es.uvigo.dagss.recetas.entidades.Usuario;
import es.uvigo.dagss.recetas.excepciones.EntidadNoEncontradaException;
import es.uvigo.dagss.recetas.excepciones.PasswordIncorrectaException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Date;
import java.util.Optional;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioDAO usuarioDAO;

    public UsuarioServiceImpl(UsuarioDAO usuarioDAO) {
        this.usuarioDAO = usuarioDAO;
    }

    @Override
    @Transactional(readOnly = true)
    public Usuario autenticar(String login, String password) {
        return usuarioDAO.findByLogin(login)
        .map(usuario -> {
            if (usuario.getPassword().equals(password)) return usuario;
            throw new PasswordIncorrectaException("Contraseña incorrecta.");
        })
        .orElseThrow(() -> new EntidadNoEncontradaException("Usuario no encontrado."));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Usuario> buscarPorId(Long id) {
        return usuarioDAO.findById(id);
    }

    @Override
    @Transactional
    public void registrarAcceso(Usuario usuario) {
        // Actualizamos el atributo ultimoAcceso de la entidad Usuario
        usuario.setUltimoAcceso(new Date());
        usuarioDAO.save(usuario);
    }
}