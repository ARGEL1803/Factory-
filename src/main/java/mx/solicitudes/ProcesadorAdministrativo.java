package mx.solicitudes;

/** CREADOR CONCRETO B: produce solicitudes administrativas (folio ADM-0001, ...). */
public class ProcesadorAdministrativo extends ProcesadorDeSolicitudes {
    @Override
    protected Solicitud crearSolicitud(int numero, String solicitante, String asunto) {
        return new SolicitudAdministrativa(String.format("ADM-%04d", numero), solicitante, asunto);
    }
}
