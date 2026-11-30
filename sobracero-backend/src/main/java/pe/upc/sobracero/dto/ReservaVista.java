package pe.upc.sobracero.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ReservaVista(Long id, String codigo, String estado, int cantidad, BigDecimal monto,
                           Long ofertaId, String ofertaTitulo, String comercioNombre, String comercioDireccion,
                           LocalDateTime recojoDesde, LocalDateTime recojoHasta, LocalDateTime creadoEn) {}
