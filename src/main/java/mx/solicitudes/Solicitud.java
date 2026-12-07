package mx.solicitudes;

/** PRODUCTO (interfaz): cualquier solicitud que el sistema pueda procesar. */
public interface Solicitud {
    String folio();
    String solicitante();
    String asunto();
    /** Tipo legible de la solicitud. */
    String tipo();
    /** Área que debe atenderla. */
    String areaResponsable();
    /** Días hábiles máximos para responder. */
    int plazoRespuestaDias();
}
