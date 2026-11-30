package pe.upc.sobracero.dto;

import java.math.BigDecimal;

public record ImpactoOrganizacion(BigDecimal recibidoKg, long donacionesCompletadas, BigDecimal co2EvitadoKg) {}
