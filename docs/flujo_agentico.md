# Flujo agéntico de desarrollo

## Objetivo
Implementar de forma estructurada y verificable el patrón creacional Factory Method en Java 17 para que cada variante de procesador defina qué solicitud concreta crear, manteniendo estable el flujo general de atención.

## Entradas
- Descripción del sistema (SRS del proyecto): tipos de trámite y su flujo de atención
- Criterios de aceptación: creador abstracto, al menos dos variantes, cliente desacoplado y comparación con Abstract Factory
- Infografía de referencia del patrón Factory Method

## Pasos, agentes, herramientas y archivos generados
| Paso | Rol / Agente | Herramienta | Archivos generados |
|---|---|---|---|
| 1. Análisis del dominio | Analista | Asistente IA (Claude) | Tipos de solicitud y flujo común |
| 2. Diseño | Arquitecto | Asistente IA (Claude) | ProcesadorDeSolicitudes (método plantilla + Factory Method) y producto Solicitud |
| 3. Modelado UML | Modelador UML | Generador SVG | docs/uml/diagrama_clases.svg, docs/uml/diagrama_secuencia.svg |
| 4. Implementación | Implementador | JDK (javac / java) | 9 archivos en src/main/java/mx/solicitudes/ |
| 5. Verificación y QA | Agente de Pruebas | JVM | PruebasFactoryMethod.java, docs/salida_ejecucion.txt, docs/salida_pruebas.txt |
| 6. Documentación | Documentador | Markdown + Python (PDF) | README.md, docs/flujo_agentico.md, docs/infografia_patron.pdf |

## Validación humana
- [ ] Compilé con `javac` en JDK 17+ y ejecuté `Aplicacion` y `PruebasFactoryMethod` sin errores.
- [ ] Verifiqué que cada procesador devuelve su producto concreto y que `procesar()` es `final`.
- [ ] Revisé que los UML (solo `.svg` en `docs/uml/`) coinciden con el código.
- [ ] Revisé que la infografía cubre definición, funcionamiento, cuándo usarlo, ventajas y limitaciones.
- Ajustes realizados por el autor: (completar).

Nota: el código se verificó durante la generación con OpenJDK 21 (modo archivo fuente); la compilación con `javac` queda a validar por el autor.
