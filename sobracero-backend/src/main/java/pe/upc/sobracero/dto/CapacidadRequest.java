package pe.upc.sobracero.dto;

import jakarta.validation.constraints.DecimalMin;
import java.math.BigDecimal;

public record CapacidadRequest(@DecimalMin(value = "0", message = "La capacidad no puede ser negativa") BigDecimal capacidadDiariaKg) {}
