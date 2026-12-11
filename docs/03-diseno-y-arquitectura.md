# 03. Diseño, arquitectura, implementación y entrega

## Arquitectura multicapa

Dividimos el programa en cinco paquetes para evitar que toda la lógica quede en Main.

| Paquete | Clases | Responsabilidad |
|---|---|---|
| app | Main | Crear repositorios, servicio y menú e iniciar la aplicación. |
| model | Persona, Cliente, Barbero, Servicio, Cita | Representar los datos del negocio y validar atributos. |
| repository | ClienteRepository, BarberoRepository, CitaRepository | Guardar, buscar por ID y listar registros en memoria. |
| service | AgendaService | Coordinar operaciones, validar horarios y calcular reportes. |
| view | Menu | Leer entradas, mostrar opciones y manejar errores. |

Flujo: Main crea los componentes; Menu solicita operaciones a AgendaService; el servicio utiliza repositorios y objetos del modelo; Menu muestra los resultados.

## Diseño de clases

Persona es una clase abstracta con ID, nombre y teléfono. Cliente y Barbero heredan sus datos y sobrescriben mostrarInformacion(). Barbero agrega especialidad. Servicio representa el nombre, precio y duración de un servicio. Cita relaciona un cliente, un barbero y un servicio, guarda fecha y hora y estado de cancelación. Cada cita tiene exactamente uno de cada participante y servicio; cada uno puede aparecer en varias citas.

Los repositorios mantienen colecciones ArrayList y evitan IDs duplicados dentro de cada colección. AgendaService contiene los tres repositorios y el catálogo de servicios. Menu utiliza AgendaService para realizar las operaciones.

![Diagrama UML](uml/diagrama-clases.png)

[Archivo UML editable](uml/diagrama-clases.dot).

## Implementación

| Concepto | Aplicación en el código |
|---|---|
| Encapsulamiento | Atributos privados en Persona y Cita, getters y setters con validaciones. |
| Herencia y abstracción | Persona es abstracta; Cliente y Barbero extienden Persona. |
| Sobrescritura | Cliente y Barbero implementan mostrarInformacion(); Cita sobrescribe toString(). |
| Condicionales | if para validar datos y horarios; switch para seleccionar opciones. |
| Ciclos | do-while en Menu y for en búsquedas, horarios y reportes. |
| Colecciones | ArrayList en repositorios y catálogo. |
| Reutilización | buscarCita(), validarHorario(), validarActiva() y métodos de lectura del menú. |
| Excepciones | Menu captura NumberFormatException, DateTimeParseException e IllegalArgumentException y muestra mensajes. |
| Fechas | LocalDateTime y DateTimeFormatter con validación estricta. |

### Algoritmo de agendamiento

1. Buscar cliente, barbero y servicio por ID.
2. Verificar que la fecha sea futura.
3. Calcular la hora de finalización sumando la duración del servicio.
4. Recorrer las citas no canceladas y verificar cruces: el inicio nuevo debe ser anterior al fin existente y el fin nuevo posterior al inicio existente para que haya un cruce.
5. Rechazar el cruce si corresponde al mismo cliente o barbero.
6. Crear la cita y guardarla, verificando que el ID no esté repetido.

### Persistencia

Los registros se almacenan en memoria, sin archivos ni base de datos. Al finalizar el programa se pierde la información registrada.

## Trazabilidad

| Requisito | Clases relacionadas | Prueba asociada |
|---|---|---|
| RF-01 | Menu, AgendaService, Cliente, Persona, ClienteRepository | Registro previo a CP-01; prueba independiente pendiente. |
| RF-02 | Menu, AgendaService, Barbero, Persona, BarberoRepository | Registro previo a CP-01; prueba independiente pendiente. |
| RF-03 | Menu, AgendaService, repositorios, Servicio | Consulta previa al agendamiento; prueba independiente pendiente. |
| RF-04 | Menu, AgendaService, Cita, Servicio, repositorios | CP-01, CP-02, CP-03, CP-04 |
| RF-05 | Menu, AgendaService, CitaRepository, Cita | Prueba independiente pendiente. |
| RF-06 | Menu, AgendaService, CitaRepository, Cita | CP-05 (ID inexistente); reprogramación exitosa pendiente. |
| RF-07 | Menu, AgendaService, CitaRepository, Cita | CP-06 |
| RF-08 | Menu, AgendaService, Cita, Servicio | CP-06 |

## Entrega y ejecución

Repositorio: https://github.com/Nicolas-004/examen-final

Desde Git Bash, en la raíz del proyecto:

```bash
java -version
javac -version
javac -encoding UTF-8 -d out $(find src -name '*.java')
java -cp out app.Main
```

La versión local de referencia fue probada con Java 21 según el registro de pruebas. El equipo reporta Java 27 instalado; falta verificar compilación y ejecución de la rama main con esa versión. No se deben subir los archivos .class ni la carpeta out.

Para demostrar el flujo principal, registrar cliente y barbero, seleccionar un servicio, agendar una cita futura, consultarla y cancelar o reprogramar según corresponda. Consultar el reporte final.

[README](../README.md) | [Plan de pruebas](04-pruebas.md) | [Evidencia de consola](evidencias/evidencia-pruebas.txt)
