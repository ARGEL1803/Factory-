package mx.solicitudes;

import java.io.OutputStream;
import java.io.PrintStream;
import java.lang.reflect.Modifier;

/** Pruebas de comprobación del Factory Method (sin dependencias externas). */
public class PruebasFactoryMethod {

    public static void main(String[] args) throws Exception {
        PrintStream original = System.out;
        System.setOut(new PrintStream(OutputStream.nullOutputStream()));
        try {
            probarProductoPorVariante();
            probarFoliosConsecutivos();
            probarValidacion();
            probarEstructuraDelFlujo();
        } finally {
            System.setOut(original);
        }
        System.out.println("OK: Todas las pruebas de Factory Method pasaron correctamente.");
    }

    private static void probarProductoPorVariante() {
        Solicitud a = new ProcesadorAcademico().procesar("Ana", "Constancia");
        Solicitud b = new ProcesadorAdministrativo().procesar("Luis", "Domicilio");
        Solicitud c = new ProcesadorQueja().procesar("María", "Ruido");
        comprobar(a instanceof SolicitudAcademica && a.folio().startsWith("ACA-"), "El procesador académico creó otro producto");
        comprobar(b instanceof SolicitudAdministrativa && b.folio().startsWith("ADM-"), "El procesador administrativo creó otro producto");
        comprobar(c instanceof SolicitudQueja && c.folio().startsWith("QUE-"), "El procesador de quejas creó otro producto");
        comprobar(a.plazoRespuestaDias() == 5 && b.plazoRespuestaDias() == 10 && c.plazoRespuestaDias() == 3, "Plazos incorrectos");
    }

    private static void probarFoliosConsecutivos() {
        ProcesadorDeSolicitudes p = new ProcesadorAcademico();
        comprobar(p.procesar("A", "Uno").folio().equals("ACA-0001"), "El primer folio no es ACA-0001");
        comprobar(p.procesar("B", "Dos").folio().equals("ACA-0002"), "El segundo folio no es ACA-0002");
        comprobar(p.getRegistradas().size() == 2, "El procesador no registró las dos solicitudes");
    }

    private static void probarValidacion() {
        ProcesadorDeSolicitudes p = new ProcesadorQueja();
        boolean fallo = false;
        try { p.procesar(" ", "Asunto"); } catch (IllegalArgumentException e) { fallo = true; }
        comprobar(fallo, "No se validó el solicitante vacío");
        comprobar(p.getRegistradas().isEmpty(), "Se registró una solicitud inválida");
    }

    private static void probarEstructuraDelFlujo() throws Exception {
        int modProcesar = ProcesadorDeSolicitudes.class.getMethod("procesar", String.class, String.class).getModifiers();
        int modFabrica = ProcesadorDeSolicitudes.class
                .getDeclaredMethod("crearSolicitud", int.class, String.class, String.class).getModifiers();
        comprobar(Modifier.isFinal(modProcesar), "El método plantilla debería ser final");
        comprobar(Modifier.isAbstract(modFabrica), "El Factory Method debería ser abstracto");
    }

    private static void comprobar(boolean condicion, String mensaje) {
        if (!condicion) throw new AssertionError(mensaje);
    }
}
