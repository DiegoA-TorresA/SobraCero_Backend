package pe.upc.sobracero.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

/** Fila del registro de donaciones recibidas (formato pensado para la Ley 30498). */
public record FilaRegistro(LocalDateTime fecha, String donante, String donanteRuc, String tipoAlimento,
                           int cantidad, BigDecimal pesoKg, String beneficiario, boolean deducible, String codigo) {}
