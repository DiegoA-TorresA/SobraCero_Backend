package pe.upc.sobracero.controller;

import pe.upc.sobracero.dto.NotificacionesVista;
import pe.upc.sobracero.repository.NotificacionRepository;
import pe.upc.sobracero.security.UsuarioActual;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notificaciones")
@RequiredArgsConstructor
@Tag(name = "Notificaciones")
public class NotificacionController {

    private final NotificacionRepository repositorio;

    @GetMapping
    public NotificacionesVista mias() {
        Long uid = UsuarioActual.id();
        return new NotificacionesVista(repositorio.countByUsuarioIdAndLeidaFalse(uid),
                repositorio.findTop30ByUsuarioIdOrderByIdDesc(uid));
    }

    @PostMapping("/leer-todas")
    @Transactional
    public void leerTodas() {
        repositorio.marcarTodasLeidas(UsuarioActual.id());
    }
}
