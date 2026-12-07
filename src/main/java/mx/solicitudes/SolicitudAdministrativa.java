package mx.solicitudes;

/** PRODUCTO CONCRETO B: trámites administrativos (domicilio, pagos, credenciales). */
public record SolicitudAdministrativa(String folio, String solicitante, String asunto) implements Solicitud {
    @Override public String tipo() { return "Trámite administrativo"; }
    @Override public String areaResponsable() { return "Servicios Administrativos"; }
    @Override public int plazoRespuestaDias() { return 10; }
}
