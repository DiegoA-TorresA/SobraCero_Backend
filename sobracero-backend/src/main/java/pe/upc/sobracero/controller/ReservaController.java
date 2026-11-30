package pe.upc.sobracero.controller;

import pe.upc.sobracero.dto.CanjearRequest;
import pe.upc.sobracero.dto.ReservaVista;
import pe.upc.sobracero.dto.ReservarRequest;
import pe.upc.sobracero.security.UsuarioActual;
import pe.upc.sobracero.services.ReservaService;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservas")
@RequiredArgsConstructor
@Tag(name = "Reservas")
public class ReservaController {

    private final ReservaService servicio;

    /** metodoPago: YAPE, PLIN, TARJETA. Usa TARJETA_RECHAZADA para simular un pago rechazado. */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('CONSUMIDOR')")
    public ReservaVista reservar(@Valid @RequestBody ReservarRequest req) {
        return servicio.reservar(UsuarioActual.id(), req.ofertaId(), req.cantidad(), req.metodoPago());
    }

    @GetMapping("/mias")
    @PreAuthorize("hasRole('CONSUMIDOR')")
    public List<ReservaVista> mias() {
        return servicio.mias(UsuarioActual.id());
    }

    /** El comercio confirma el recojo con el código de reserva. */
    @PostMapping("/canjear")
    @PreAuthorize("hasRole('COMERCIO')")
    public ReservaVista canjear(@Valid @RequestBody CanjearRequest req) {
        return servicio.canjear(UsuarioActual.id(), req.codigo());
    }
}
