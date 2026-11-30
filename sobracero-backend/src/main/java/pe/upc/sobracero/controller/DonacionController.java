package pe.upc.sobracero.controller;

import pe.upc.sobracero.dto.CompletarRequest;
import pe.upc.sobracero.dto.DonacionVista;
import pe.upc.sobracero.dto.FilaRegistro;
import pe.upc.sobracero.security.UsuarioActual;
import pe.upc.sobracero.services.DonacionService;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/donaciones")
@RequiredArgsConstructor
@Tag(name = "Donaciones")
public class DonacionController {

    private final DonacionService servicio;

    /** US11: donaciones ofrecidas / aceptadas / completadas de mi organización. */
    @GetMapping("/mias")
    @PreAuthorize("hasRole('ORGANIZACION')")
    public List<DonacionVista> mias() {
        return servicio.deOrganizacion(UsuarioActual.id());
    }

    @PostMapping("/{id}/aceptar")
    @PreAuthorize("hasRole('ORGANIZACION')")
    public DonacionVista aceptar(@PathVariable Long id) {
        return servicio.aceptar(UsuarioActual.id(), id);
    }

    @PostMapping("/{id}/rechazar")
    @PreAuthorize("hasRole('ORGANIZACION')")
    public void rechazar(@PathVariable Long id) {
        servicio.rechazar(UsuarioActual.id(), id);
    }

    /** US12: confirmar el recojo con el código. */
    @PostMapping("/completar")
    @PreAuthorize("hasRole('ORGANIZACION')")
    public DonacionVista completar(@Valid @RequestBody CompletarRequest req) {
        return servicio.completar(UsuarioActual.id(), req.codigo());
    }

    /** US13: registro de donaciones recibidas (Ley 30498). */
    @GetMapping("/registro")
    @PreAuthorize("hasRole('ORGANIZACION')")
    public List<FilaRegistro> registro() {
        return servicio.registro(UsuarioActual.id());
    }

    /** Donaciones generadas por las ofertas de mi comercio. */
    @GetMapping("/comercio")
    @PreAuthorize("hasRole('COMERCIO')")
    public List<DonacionVista> deComercio() {
        return servicio.deComercio(UsuarioActual.id());
    }
}
