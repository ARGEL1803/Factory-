package mx.solicitudes;

/** PRODUCTO CONCRETO C: quejas y sugerencias, con el plazo de respuesta más corto. */
public record SolicitudQueja(String folio, String solicitante, String asunto) implements Solicitud {
    @Override public String tipo() { return "Queja o sugerencia"; }
    @Override public String areaResponsable() { return "Atención Ciudadana"; }
    @Override public int plazoRespuestaDias() { return 3; }
}
