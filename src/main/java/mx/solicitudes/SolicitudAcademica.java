package mx.solicitudes;

/** PRODUCTO CONCRETO A: trámites escolares (constancias, historial, etc.). */
public record SolicitudAcademica(String folio, String solicitante, String asunto) implements Solicitud {
    @Override public String tipo() { return "Trámite académico"; }
    @Override public String areaResponsable() { return "Control Escolar"; }
    @Override public int plazoRespuestaDias() { return 5; }
}
