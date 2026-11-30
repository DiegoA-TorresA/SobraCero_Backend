package pe.upc.sobracero.dto;

import java.math.BigDecimal;

public record Distintivo(boolean otorgado, BigDecimal minKg, BigDecimal avancePct, String mensaje) {}
