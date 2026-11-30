package pe.upc.sobracero.dto;

import pe.upc.sobracero.entities.Notificacion;

import java.util.List;

public record NotificacionesVista(long sinLeer, List<Notificacion> items) {}
