package es.uvigo.dagss.recetas.daos;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import es.uvigo.dagss.recetas.entidades.Administrador;
import java.util.List;
import java.util.Optional;

@Repository
public interface AdministradorDAO extends JpaRepository<Administrador, Long> {

    // Para HU-A2: Permite buscar administradores por nombre para el listado de gestión
    List<Administrador> findByNombreContainingIgnoreCase(String nombre);

    // Para HU-C1: Necesario para recuperar el administrador por su nombre de usuario
    Optional<Administrador> findByLogin(String login);
}