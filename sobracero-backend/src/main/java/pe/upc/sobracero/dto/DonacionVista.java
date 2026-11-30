package pe.upc.sobracero.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

public record DonacionVista(Long id, String codigo, String estado, String ofertaTitulo, String categoria,
                            int cantidad, BigDecimal pesoKg, String comercioNombre, String comercioDireccion,
                            double latitud, double longitud, double distanciaKm,
                            LocalDateTime recojoDesde, LocalDateTime recojoHasta, LocalDateTime completadaEn,
                            String organizacionNombre) {}
