package pe.upc.sobracero.dto;

import jakarta.validation.constraints.NotBlank;

public record PlanRequest(@NotBlank(message = "Indica el plan") String plan) {}
