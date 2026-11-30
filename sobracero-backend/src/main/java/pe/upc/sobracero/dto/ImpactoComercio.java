package pe.upc.sobracero.dto;

import java.math.BigDecimal;

public record ImpactoComercio(BigDecimal vendidoKg, BigDecimal donadoKg, BigDecimal rescatadoKg, BigDecimal perdidoKg,
                              BigDecimal ingresos, BigDecimal co2EvitadoKg, long donacionesCompletadas,
                              String plan, Distintivo distintivo) {}
