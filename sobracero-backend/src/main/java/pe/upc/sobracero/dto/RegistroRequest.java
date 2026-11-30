package pe.upc.sobracero.dto;

import pe.upc.sobracero.security.Role;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record RegistroRequest(
        @NotBlank(message = "El correo es obligatorio") @Email(message = "Correo inválido") String correo,
        @NotBlank(message = "La contraseña es obligatoria")
        @Size(min = 8, message = "La contraseña debe tener al menos 8 caracteres") String clave,
        @NotNull(message = "El rol es obligatorio") Role rol,
        @NotBlank(message = "El nombre es obligatorio") String nombre,
        String ruc, String direccion, String distrito,
        Double latitud, Double longitud, BigDecimal capacidadDiariaKg) {}
