package pe.upc.sobracero.dto;

import jakarta.validation.constraints.NotBlank;

public record CompletarRequest(@NotBlank(message = "Ingresa el código de la donación") String codigo) {}
