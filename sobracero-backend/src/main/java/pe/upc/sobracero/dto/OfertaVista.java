package pe.upc.sobracero.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/** Oferta enriquecida con datos del comercio y distancia, lista para pintar en el mapa. */
public record OfertaVista(
        Long id, Long comercioId, String comercioNombre, String comercioDireccion,
        double latitud, double longitud, double distanciaKm,
        String titulo, String descripcion, String categoria, int cantidad,
        BigDecimal pesoUnitarioKg, BigDecimal precioOriginal, BigDecimal precioDescuento, LocalDate venceEl,
        LocalDateTime recojoDesde, LocalDateTime recojoHasta) {}
