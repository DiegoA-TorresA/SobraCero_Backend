package pe.upc.sobracero.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record CrearOfertaRequest(
        @NotBlank(message = "Escribe el nombre del producto") @Size(max = 100, message = "El nombre del producto no puede superar los 100 caracteres") String titulo,
        @Size(max = 255, message = "La descripción no puede superar los 255 caracteres") String descripcion,
        @NotBlank(message = "Selecciona una categoría") String categoria,
        @Min(value = 1, message = "La cantidad debe ser al menos 1") int cantidad,
        @DecimalMin(value = "0.01", message = "Indica el peso por unidad (kg)") BigDecimal pesoUnitarioKg,
        @NotNull(message = "Indica el precio original") @DecimalMin(value = "0.01", message = "El precio original debe ser mayor a 0") BigDecimal precioOriginal,
        @NotNull(message = "Indica el precio con descuento") @DecimalMin(value = "0.00", message = "El precio con descuento no puede ser negativo") BigDecimal precioDescuento,
        @NotNull(message = "Completa la fecha de vencimiento para publicar") LocalDate venceEl,
        @NotNull(message = "Indica la hora de inicio del recojo") LocalDateTime recojoDesde,
        @NotNull(message = "Indica la hora límite del recojo") LocalDateTime recojoHasta) {}
