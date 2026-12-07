package mx.solicitudes;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * CREADOR (clase abstracta). Define el flujo general y estable de atención y delega en las
 * subclases la decisión de qué solicitud concreta crear mediante el FACTORY METHOD.
 *
 * Suposición: la ejecución es secuencial (un procesador atiende un trámite a la vez),
 * por eso la lista de registradas no requiere sincronización.
 */
public abstract class ProcesadorDeSolicitudes {

    private final AtomicInteger consecutivo = new AtomicInteger(0);
    private final List<Solicitud> registradas = new ArrayList<>();

    /** Método plantilla: el orden de los pasos es estable y las subclases no pueden alterarlo. */
    public final Solicitud procesar(String solicitante, String asunto) {
        validar(solicitante, asunto);
        Solicitud solicitud = crearSolicitud(consecutivo.incrementAndGet(), solicitante, asunto); // Factory Method
        registradas.add(solicitud);
        notificar(solicitud);
        return solicitud;
    }

    /** FACTORY METHOD: cada variante decide qué producto concreto crear. */
    protected abstract Solicitud crearSolicitud(int numero, String solicitante, String asunto);

    private void validar(String solicitante, String asunto) {
        if (solicitante == null || solicitante.isBlank() || asunto == null || asunto.isBlank()) {
            throw new IllegalArgumentException("El solicitante y el asunto son obligatorios.");
        }
    }

    /** Paso común del flujo: informa el plazo y el área responsable. */
    protected void notificar(Solicitud solicitud) {
        System.out.printf("   [Notificación] %s registrada. Área: %s. Plazo: %d días hábiles.%n",
                solicitud.folio(), solicitud.areaResponsable(), solicitud.plazoRespuestaDias());
    }

    public List<Solicitud> getRegistradas() {
        return List.copyOf(registradas);
    }
}
