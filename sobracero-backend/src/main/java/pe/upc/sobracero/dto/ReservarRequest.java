package pe.upc.sobracero.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ReservarRequest(
        @NotNull(message = "Indica la oferta") Long ofertaId,
        @Min(value = 1, message = "La cantidad debe ser al menos 1") int cantidad,
        @NotBlank(message = "Indica el método de pago") String metodoPago) {}
