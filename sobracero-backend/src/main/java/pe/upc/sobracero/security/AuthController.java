package pe.upc.sobracero.security;

import pe.upc.sobracero.dto.LoginRequest;
import pe.upc.sobracero.dto.RegistroRequest;
import pe.upc.sobracero.dto.RespuestaAutenticacion;
import pe.upc.sobracero.dto.UsuarioVista;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/autenticacion")
@RequiredArgsConstructor
@Tag(name = "Autenticación")
public class AuthController {

    private final AutenticacionService servicio;

    /** Registro de consumidor, comercio u organización social. Comercios y organizaciones nacen PENDIENTE. */
    @PostMapping("/registro")
    @ResponseStatus(HttpStatus.CREATED)
    public RespuestaAutenticacion registro(@Valid @RequestBody RegistroRequest req) {
        return servicio.registrar(req);
    }

    @PostMapping("/login")
    public RespuestaAutenticacion login(@Valid @RequestBody LoginRequest req) {
        return servicio.login(req);
    }

    @GetMapping("/yo")
    public UsuarioVista yo() {
        return servicio.yo(UsuarioActual.id());
    }
}
