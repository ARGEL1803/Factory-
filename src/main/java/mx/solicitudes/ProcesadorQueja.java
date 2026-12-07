package mx.solicitudes;

/** CREADOR CONCRETO C: produce quejas y sugerencias (folio QUE-0001, ...). */
public class ProcesadorQueja extends ProcesadorDeSolicitudes {
    @Override
    protected Solicitud crearSolicitud(int numero, String solicitante, String asunto) {
        return new SolicitudQueja(String.format("QUE-%04d", numero), solicitante, asunto);
    }
}
