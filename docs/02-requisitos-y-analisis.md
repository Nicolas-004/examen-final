# 02. Requisitos y análisis — Agenda Barbería

## Requisitos funcionales

| Código | Nombre | Descripción | Prioridad | Criterio de aceptación |
|---|---|---|---|---|
| RF-01 | Registrar clientes | Guardar ID, nombre y teléfono. | Alta | Cliente válido aparece en el listado; ID repetido se rechaza. |
| RF-02 | Registrar barberos | Guardar ID, nombre, teléfono y especialidad. | Alta | Barbero válido aparece en el listado. |
| RF-03 | Consultar información | Listar clientes, barberos y servicios. | Alta | Se muestran los registros existentes y los tres servicios. |
| RF-04 | Agendar citas | Asociar cliente, barbero, servicio y fecha. | Alta | Se registra una cita futura sin cruces y con ID único. |
| RF-05 | Consultar citas | Listar citas y sus estados. | Alta | Se muestran datos y estado de cada cita registrada. |
| RF-06 | Reprogramar citas | Cambiar fecha y hora de una cita activa. | Alta | Se actualiza el horario si es futuro y no presenta cruces. |
| RF-07 | Cancelar citas | Cambiar el estado de una cita a cancelada. | Alta | La cita permanece registrada, pero deja de contar como activa. |
| RF-08 | Generar reporte | Contar citas no canceladas y sumar sus precios. | Media | El reporte coincide con las citas no canceladas. |

## Requisitos no funcionales

| Código | Requisito | Criterio verificable |
|---|---|---|
| RNF-01 | Facilidad de uso | Menú numerado con opciones y solicitudes de datos claras. |
| RNF-02 | Organización | Código separado en app, model, repository, service y view. |
| RNF-03 | Validación y mensajes | Entradas inválidas generan mensajes comprensibles sin terminar normalmente el menú. |
| RNF-04 | Mantenimiento | Clases y métodos con responsabilidades separadas. |
| RNF-05 | Compatibilidad | Compilar y ejecutar con el JDK 27 del equipo; verificación final pendiente. |

## Análisis de procesos

En todos los procesos el actor directo es el encargado de la barbería.

| RF | Entradas | Proceso y salida | Validaciones, reglas y errores |
|---|---|---|---|
| 01 | ID, nombre, teléfono | Crear Cliente y guardarlo; mensaje de registro. | ID positivo y único en clientes, nombre obligatorio, teléfono de diez dígitos. |
| 02 | ID, nombre, teléfono, especialidad | Crear Barbero y guardarlo; mensaje de registro. | Mismas reglas de persona, especialidad obligatoria, ID único en barberos. |
| 03 | Opción del menú | Consultar colecciones y mostrar registros. | Opción válida; si no hay registros de personas, el listado queda vacío. |
| 04 | ID cita, IDs cliente, barbero y servicio, fecha y hora | Buscar participantes, comprobar disponibilidad y guardar Cita; mostrar datos. | IDs existentes, ID cita positivo y único, fecha futura, formato válido, sin cruces del cliente ni del barbero. |
| 05 | Opción 7 | Recuperar citas y mostrar sus datos y estado. | Si no existen citas, el listado queda vacío. |
| 06 | ID cita, nueva fecha y hora | Buscar cita, validar y actualizar horario; confirmar cambio. | Cita existente y no cancelada, fecha futura, sin cruces; se excluye la propia cita al comparar. |
| 07 | ID cita | Buscar y marcar como cancelada; confirmar. | Rechazar cita inexistente o ya cancelada. |
| 08 | Opción 10 | Recorrer citas no canceladas, contar y sumar precios; mostrar reporte. | Excluir canceladas; si no hay activas, mostrar cero. No equivale a dinero efectivamente cobrado. |

## Historias de usuario

| RF | Historia | Aceptación |
|---|---|---|
| 01 | Como encargado, quiero registrar clientes para identificar sus citas. | Registrar datos válidos y consultar el cliente. |
| 02 | Como encargado, quiero registrar barberos para asignar servicios. | Registrar especialidad y consultar el barbero. |
| 03 | Como encargado, quiero consultar información para elegir participantes y servicios. | Mostrar clientes, barberos y catálogo. |
| 04 | Como encargado, quiero agendar citas para organizar la atención. | Aceptar horario libre y rechazar cruce. |
| 05 | Como encargado, quiero consultar citas para conocer la agenda. | Mostrar cliente, barbero, servicio, fecha, hora y estado. |
| 06 | Como encargado, quiero cambiar una cita para atender cambios de horario. | Mostrar la nueva fecha si es válida. |
| 07 | Como encargado, quiero cancelar citas para liberar horarios. | La cita queda cancelada y no bloquea nuevas reservas. |
| 08 | Como encargado, quiero consultar un reporte para conocer las citas e ingresos estimados. | Contar y sumar únicamente citas no canceladas. |

## Reglas del negocio

- Servicios iniciales: corte clásico ($20.000, 30 minutos), degradado ($25.000, 45 minutos) y barba ($15.000, 20 minutos).
- Formato de fecha: AAAA-MM-DD HH:mm, con validación estricta.
- Una cita puede comenzar exactamente cuando termina otra; no puede cruzarse con otra cita no cancelada del mismo cliente o barbero.
- Una cita cancelada no se puede reprogramar ni cancelar nuevamente.
- Los datos se conservan solo durante la ejecución. No se validan jornadas laborales ni se distingue una cita atendida de una cita pendiente.

[Diseño](03-diseno-y-arquitectura.md) | [Pruebas](04-pruebas.md) | [README](../README.md)
