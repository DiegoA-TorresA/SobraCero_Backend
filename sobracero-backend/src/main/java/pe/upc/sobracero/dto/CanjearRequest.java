package pe.upc.sobracero.dto;

import jakarta.validation.constraints.NotBlank;

public record CanjearRequest(@NotBlank(message = "Ingresa el código") String codigo) {}
