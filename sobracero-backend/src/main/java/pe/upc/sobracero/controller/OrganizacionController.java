package pe.upc.sobracero.controller;

import pe.upc.sobracero.dto.CapacidadRequest;
import pe.upc.sobracero.dto.RechazoRequest;
import pe.upc.sobracero.dto.ValidarRequest;
import pe.upc.sobracero.entities.EstadoCuenta;
import pe.upc.sobracero.entities.OrganizacionSocial;
import pe.upc.sobracero.repository.OrganizacionSocialRepository;
import pe.upc.sobracero.security.UsuarioActual;
import pe.upc.sobracero.services.ExcepcionApi;
import pe.upc.sobracero.services.NotificacionService;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/organizaciones")
@RequiredArgsConstructor
@Tag(name = "Organizaciones sociales")
public class OrganizacionController {

    private final OrganizacionSocialRepository repositorio;
    private final NotificacionService notificaciones;

    @GetMapping("/yo")
    @PreAuthorize("hasRole('ORGANIZACION')")
    public OrganizacionSocial yo() {
        return repositorio.findByUsuarioId(UsuarioActual.id())
                .orElseThrow(() -> ExcepcionApi.noEncontrado("Organización no encontrada"));
    }

    /** US14: la organización declara su capacidad diaria de recojo. */
    @PatchMapping("/yo/capacidad")
    @PreAuthorize("hasRole('ORGANIZACION')")
    public OrganizacionSocial capacidad(@Valid @RequestBody CapacidadRequest req) {
        OrganizacionSocial o = yo();
        o.setCapacidadDiariaKg(req.capacidadDiariaKg());
        return repositorio.save(o);
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public List<OrganizacionSocial> listar(@RequestParam(required = false) EstadoCuenta estado) {
        return estado == null ? repositorio.findAll() : repositorio.findByEstado(estado);
    }

    /** US18 + US19: aprueba y, si tiene calificación SUNAT vigente, la marca como apta para donaciones deducibles. */
    @PatchMapping("/{id}/validar")
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public OrganizacionSocial validar(@PathVariable Long id, @RequestBody(required = false) ValidarRequest req) {
        OrganizacionSocial o = buscar(id);
        o.setEstado(EstadoCuenta.VALIDADA);
        o.setMotivoRechazo(null);
        o.setDeducibleSunat(req != null && req.deducibleSunat());
        notificaciones.notificar(o.getUsuarioId(), "Cuenta validada",
                o.isDeducibleSunat()
                        ? "Tu organización fue validada y es apta para donaciones deducibles."
                        : "Tu organización fue validada para recibir donaciones. Falta la calificación SUNAT para donaciones deducibles.");
        return repositorio.save(o);
    }

    @PatchMapping("/{id}/rechazar")
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    public OrganizacionSocial rechazar(@PathVariable Long id, @Valid @RequestBody RechazoRequest req) {
        OrganizacionSocial o = buscar(id);
        o.setEstado(EstadoCuenta.RECHAZADA);
        o.setMotivoRechazo(req.motivo());
        notificaciones.notificar(o.getUsuarioId(), "Cuenta rechazada", "Motivo: " + req.motivo());
        return repositorio.save(o);
    }

    private OrganizacionSocial buscar(Long id) {
        return repositorio.findById(id).orElseThrow(() -> ExcepcionApi.noEncontrado("Organización no encontrada"));
    }
}
