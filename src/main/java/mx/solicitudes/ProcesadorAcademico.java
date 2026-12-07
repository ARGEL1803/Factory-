package mx.solicitudes;

/** CREADOR CONCRETO A: produce solicitudes académicas (folio ACA-0001, ACA-0002, ...). */
public class ProcesadorAcademico extends ProcesadorDeSolicitudes {
    @Override
    protected Solicitud crearSolicitud(int numero, String solicitante, String asunto) {
        return new SolicitudAcademica(String.format("ACA-%04d", numero), solicitante, asunto);
    }
}
