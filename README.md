# Sistema de Atención y Seguimiento de Solicitudes — Factory Method (Método de fábrica)

Autor: Eduardo Angel Nicolas Pelcastre · Patrón creacional evaluado: **Factory Method**

## 1. Problema y caso de uso
El Sistema de Atención y Seguimiento de Solicitudes atiende varios tipos de trámite: **académicos**, **administrativos** y **quejas o sugerencias**. Todos siguen el mismo flujo (validar los datos, crear la solicitud, registrarla y notificar el plazo), pero cada tipo tiene su propio folio, área responsable y plazo de respuesta. Si el flujo creara cada solicitud con `new` y condicionales (`if tipo == ...`), cada tipo nuevo obligaría a modificar el código central.

**Caso de uso implementado:** `ProcesadorDeSolicitudes` define el flujo estable en el método plantilla `procesar()`. El paso de creación se delega al Factory Method `crearSolicitud()`, que implementan `ProcesadorAcademico`, `ProcesadorAdministrativo` y `ProcesadorQueja`; cada uno devuelve su solicitud concreta.

## 2. Patrón aplicado: Factory Method
- **Patrón aplicado:** Factory Method (Método de fábrica). Define un método para crear objetos en una clase base y deja que las subclases decidan qué clase concreta instanciar.
- **Flujo estable:** `procesar()` es `final`, por lo que las variantes no pueden alterar el orden de los pasos; solo deciden el producto.
- **Cliente desacoplado:** `Aplicacion` trabaja con `ProcesadorDeSolicitudes` y `Solicitud`, nunca con las clases concretas de producto.
- **Suposición:** la ejecución es secuencial (un procesador atiende un trámite a la vez); por eso no se sincroniza la lista de solicitudes registradas.

### Diferencia frente a Abstract Factory
- **Factory Method** crea **un solo tipo de producto** (aquí, `Solicitud`) y delega la instanciación a subclases mediante **herencia**.
- **Abstract Factory** crea **familias de varios productos relacionados** (por ejemplo formulario + comprobante de un mismo canal) mediante **composición** de una fábrica.

### Roles del patrón
| Rol | Clase |
|---|---|
| Creador | `ProcesadorDeSolicitudes` (abstracta, con el método plantilla `procesar()`) |
| Factory Method | `crearSolicitud(numero, solicitante, asunto)` |
| Creadores concretos | `ProcesadorAcademico`, `ProcesadorAdministrativo`, `ProcesadorQueja` |
| Producto | `Solicitud` (interfaz) |
| Productos concretos | `SolicitudAcademica`, `SolicitudAdministrativa`, `SolicitudQueja` |
| Cliente | `Aplicacion` |

### Ventajas y consecuencias
- **Abierto/Cerrado:** agregar un tipo nuevo (por ejemplo, solicitud de beca) requiere una subclase del creador y un producto, sin tocar el flujo ni los demás tipos.
- **Bajo acoplamiento:** el flujo general depende de la abstracción `Solicitud`, no de clases concretas.
- **Costo:** cada variante agrega dos clases (creador y producto), lo que aumenta el número de archivos.
- **Mantenimiento:** el flujo se modifica en un solo lugar y todas las variantes lo heredan.

## 3. Estructura de carpetas
```
FactoryMethod-Solicitudes/
├── README.md
├── docs/
│   ├── flujo_agentico.md
│   ├── infografia_patron.pdf
│   ├── salida_ejecucion.txt
│   ├── salida_pruebas.txt
│   └── uml/
│       ├── diagrama_clases.svg
│       └── diagrama_secuencia.svg
└── src/
    ├── main/
    │   └── java/
    │       └── mx/
    │           └── solicitudes/
    │               ├── Solicitud.java
    │               ├── SolicitudAcademica.java
    │               ├── SolicitudAdministrativa.java
    │               ├── SolicitudQueja.java
    │               ├── ProcesadorDeSolicitudes.java
    │               ├── ProcesadorAcademico.java
    │               ├── ProcesadorAdministrativo.java
    │               ├── ProcesadorQueja.java
    │               └── Aplicacion.java
    └── test/
        └── java/
            └── mx/
                └── solicitudes/
                    └── PruebasFactoryMethod.java
```

## 4. Requisitos e instrucciones de ejecución
**Requisitos:** Java JDK 17 o superior y una terminal (bash, zsh, PowerShell o CMD).

```bash
# 1. Crear carpeta de salida y compilar clases principales
mkdir -p salida
javac -encoding UTF-8 -d salida src/main/java/mx/solicitudes/*.java

# 2. Ejecutar la demostración
java -cp salida mx.solicitudes.Aplicacion

# 3. Compilar y ejecutar pruebas
javac -encoding UTF-8 -d salida src/main/java/mx/solicitudes/*.java src/test/java/mx/solicitudes/PruebasFactoryMethod.java
java -cp salida mx.solicitudes.PruebasFactoryMethod
```
En PowerShell usa `mkdir salida` y escribe cada comando en una sola línea. Si los acentos se ven mal, ejecuta `chcp 65001`.

## 5. Qué demuestra la ejecución
1. **Mismo flujo, distinto producto:** los tres procesadores ejecutan el mismo flujo y devuelven `SolicitudAcademica`, `SolicitudAdministrativa` y `SolicitudQueja`.
2. **Folios por variante:** cada procesador numera su propia serie (`ACA-0001`, `ADM-0001`, `QUE-0001`).
3. **Flujo estable:** los datos inválidos se rechazan en el método plantilla, sin importar la variante.

La salida de referencia está en `docs/salida_ejecucion.txt` y `docs/salida_pruebas.txt`.
