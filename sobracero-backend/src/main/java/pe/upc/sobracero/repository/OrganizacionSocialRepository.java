package pe.upc.sobracero.repository;

import pe.upc.sobracero.entities.EstadoCuenta;
import pe.upc.sobracero.entities.OrganizacionSocial;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface OrganizacionSocialRepository extends JpaRepository<OrganizacionSocial, Long> {
    Optional<OrganizacionSocial> findByUsuarioId(Long usuarioId);
    List<OrganizacionSocial> findByEstado(EstadoCuenta estado);
    long countByEstado(EstadoCuenta estado);
}
