package mx.solicitudes;

import java.util.List;

/** Cliente: solo conoce el creador abstracto y el producto abstracto. */
public class Aplicacion {

    public static void main(String[] args) {
        System.out.println("=== Atención y Seguimiento de Solicitudes — Demostración Factory Method ===");

        List<ProcesadorDeSolicitudes> procesadores =
                List.of(new ProcesadorAcademico(), new ProcesadorAdministrativo(), new ProcesadorQueja());
        String[][] datos = {
                {"Ana Torres", "Constancia de estudios"},
                {"Luis Pérez", "Cambio de domicilio fiscal"},
                {"María López", "Ruido excesivo en el edificio B"}};

        System.out.println("\n--- 1. Mismo flujo, distinto producto ---");
        for (int i = 0; i < procesadores.size(); i++) {
            ProcesadorDeSolicitudes procesador = procesadores.get(i);
            System.out.println("Procesador: " + procesador.getClass().getSimpleName());
            Solicitud solicitud = procesador.procesar(datos[i][0], datos[i][1]);
            System.out.printf("   Producto creado: %s | %s | %s | plazo %d días%n",
                    solicitud.getClass().getSimpleName(), solicitud.folio(), solicitud.tipo(),
                    solicitud.plazoRespuestaDias());
        }

        System.out.println("\n--- 2. Folios consecutivos por variante ---");
        ProcesadorDeSolicitudes academico = procesadores.get(0);
        Solicitud otra = academico.procesar("Pedro Ruiz", "Historial académico");
        System.out.println("Segundo trámite académico -> " + otra.folio());

        System.out.println("\n--- 3. El flujo estable valida los datos ---");
        try {
            academico.procesar("", "Trámite sin solicitante");
        } catch (IllegalArgumentException e) {
            System.out.println("Error controlado: " + e.getMessage());
        }
        System.out.println("Solicitudes registradas por el procesador académico: "
                + academico.getRegistradas().size() + " (esperado: 2)");
    }
}
