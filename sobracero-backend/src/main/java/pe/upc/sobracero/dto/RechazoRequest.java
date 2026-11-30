package pe.upc.sobracero.dto;

import jakarta.validation.constraints.NotBlank;

public record RechazoRequest(@NotBlank(message = "Indica el motivo del rechazo") String motivo) {}
