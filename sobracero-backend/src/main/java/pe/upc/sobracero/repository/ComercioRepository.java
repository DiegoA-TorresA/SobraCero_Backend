package pe.upc.sobracero.repository;

import pe.upc.sobracero.entities.Comercio;
import pe.upc.sobracero.entities.EstadoCuenta;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ComercioRepository extends JpaRepository<Comercio, Long> {
    Optional<Comercio> findByUsuarioId(Long usuarioId);
    List<Comercio> findByEstadoOrderByCreadoEnDesc(EstadoCuenta estado);
    long countByEstado(EstadoCuenta estado);
}
