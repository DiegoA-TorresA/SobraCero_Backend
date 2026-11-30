package pe.upc.sobracero.security;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Component;

/**
 * Catálogo de roles.
 * Los roles no tienen tabla propia: son el enum {@link Role} guardado como texto en la columna
 * {@code usuario.rol}. Esta clase ofrece una forma de consultarlos parecida a un repositorio,
 * sin tocar la base de datos.
 */
@Component
public class RoleRepository {

    /** Todos los roles del sistema. */
    public List<Role> findAll() {
        return List.of(Role.values());
    }

    /** Busca un rol por su nombre (sin distinguir mayúsculas), por ejemplo "COMERCIO". */
    public Optional<Role> findByName(String nombre) {
        if (nombre == null) return Optional.empty();
        return Arrays.stream(Role.values())
                .filter(r -> r.name().equalsIgnoreCase(nombre.trim()))
                .findFirst();
    }

    /** Roles con los que una persona puede registrarse por su cuenta (el administrador no). */
    public List<Role> findRegistrables() {
        return findAll().stream().filter(r -> r != Role.ADMINISTRADOR).toList();
    }
}
