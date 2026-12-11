# 05. Mantenimiento y retrospectiva — Agenda Barbería

## Limitaciones conocidas

El sistema es un prototipo académico que funciona por consola. Los datos se guardan en memoria y se pierden al cerrar el programa. Los tres servicios están definidos en el código y no existe una opción para modificar el catálogo. No contamos con cuentas de usuario, pagos, reservas en línea ni notificaciones.

## Aspectos pendientes y errores menores

- El reporte considera activa cualquier cita no cancelada, incluso si su fecha ya pasó. Los ingresos son estimados, no pagos confirmados.
- No se comprueban horarios laborales ni días de descanso de los barberos.
- Los listados vacíos no muestran un mensaje específico indicando que no hay registros.
- Falta verificar la versión publicada en GitHub con Java 27 y completar pruebas adicionales de registros duplicados y reprogramación exitosa.

Los seis casos documentados en la copia local fueron aprobados según el registro de pruebas. Esto no demuestra que el sistema esté libre de otros errores.

## Mejoras futuras

| Mejora | Beneficio | Prioridad propuesta |
|---|---|---|
| Guardar datos en archivos o base de datos | Conservar información al cerrar el programa. | Alta |
| Agregar estado atendida y control de pagos | Diferenciar citas pendientes, realizadas y canceladas. | Alta |
| Configurar jornadas y descansos | Evitar reservas fuera del horario laboral. | Alta |
| Administrar el catálogo de servicios | Cambiar precios y duraciones sin modificar el código. | Media |
| Crear interfaz gráfica | Facilitar el manejo de la agenda. | Media |
| Incorporar reservas en línea y recordatorios | Facilitar el acceso de los clientes. | Baja |

## Cambios durante el desarrollo

La estructura inicial se amplió hasta contar con modelos, repositorios, servicio y menú separados. La versión final incluye validaciones de datos, control de cruces de horarios y reporte. Estos cambios se observan al comparar las etapas iniciales con la versión final. No se dispone de un registro confirmado de todos los cambios del diseño original; se recomienda contrastarlos con los commits.

## Lecciones aprendidas

El proyecto nos ayuda a entender cómo una idea de negocio se puede convertir en clases y operaciones. Separar responsabilidades facilita localizar errores y modificar funcionalidades. Las pruebas permiten revisar no solo las operaciones exitosas, sino también los datos incorrectos y las reglas del negocio. El trabajo con Git muestra la importancia de integrar los cambios de forma ordenada y revisar la carpeta y rama antes de subir archivos.

## Decisiones para continuar el desarrollo

- Mantener la arquitectura por capas y evitar concentrar la lógica en Main.
- Conservar las validaciones de horarios en AgendaService.
- Actualizar el UML y los requisitos cuando cambien las clases o funcionalidades.
- Realizar pruebas después de cada cambio y guardar evidencias.
- Utilizar commits descriptivos e identificables por integrante.
- Revisar la persistencia antes de utilizar el programa en una barbería real.

[README](../README.md) | [Pruebas](04-pruebas.md)
