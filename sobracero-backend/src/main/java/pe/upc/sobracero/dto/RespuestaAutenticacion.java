package pe.upc.sobracero.dto;

import java.time.Instant;

public record RespuestaAutenticacion(String token, Instant expiraEn, UsuarioVista usuario) {}
