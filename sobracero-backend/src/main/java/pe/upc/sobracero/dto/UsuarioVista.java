package pe.upc.sobracero.dto;

import pe.upc.sobracero.entities.EstadoCuenta;
import pe.upc.sobracero.security.Role;

public record UsuarioVista(Long id, String correo, String nombre, Role rol, EstadoCuenta estadoCuenta) {}
