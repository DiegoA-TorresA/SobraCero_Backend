package pe.upc.sobracero.dto;

import java.time.LocalDate;
import java.util.*;

public record Prediccion(boolean disponible, String mensaje, LocalDate fechaObjetivo, int diasHistorial,
                         List<PrediccionCategoria> predicciones) {}
