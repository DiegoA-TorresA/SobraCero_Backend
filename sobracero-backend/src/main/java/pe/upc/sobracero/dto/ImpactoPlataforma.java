package pe.upc.sobracero.dto;

import java.math.BigDecimal;

public record ImpactoPlataforma(BigDecimal rescatadoKg, BigDecimal vendidoKg, BigDecimal donadoKg, BigDecimal co2EvitadoKg,
                                long comerciosActivos, long organizacionesActivas, BigDecimal metaKg, BigDecimal avanceMetaPct) {}
