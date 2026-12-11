# Plan y resultados de pruebas — Agenda Barbería

Se compiló y ejecutó la versión local AgendaBarberia_parte4_definitiva(1).zip con OpenJDK 21.0.12.1. Las pruebas se realizaron en una sola sesión de consola, registrando primero a Ana (cliente ID 1, teléfono 3001234567) y Luis (barbero ID 1, teléfono 3001234568, especialidad Corte). Se utilizó el servicio 1, Corte clásico, de 30 minutos y $20.000 COP. Las fechas de 2099 son datos ficticios para asegurar que sean futuras.

| Código | Funcionalidad | Datos de entrada | Resultado esperado | Resultado obtenido | Estado |
|---|---|---|---|---|---|
| CP-01 | Agendar cita | ID 1, cliente 1, barbero 1, servicio 1, 2099-01-01 10:00 | Cita registrada | Cita 1 agendada | Aprobado |
| CP-02 | Validar formato | ID 2, mismos participantes y servicio, fecha `fecha` | Rechazar formato | Fecha invalida. Use AAAA-MM-DD HH:mm. | Aprobado |
| CP-03 | Límite de horario | ID 2, mismos participantes y servicio, 2099-01-01 10:30 | Aceptar cita al finalizar la anterior | Cita 2 agendada | Aprobado |
| CP-04 | Conflicto de horario | ID 3, mismos participantes y servicio, 2099-01-01 10:15 | Rechazar cruce | El barbero tiene una cita en ese horario. | Aprobado |
| CP-05 | Búsqueda inexistente | Reprogramar ID 999, 2099-01-01 12:00 | Informar que no existe | Cita no encontrada. | Aprobado |
| CP-06 | Cancelación y reporte | Cancelar ID 1 y consultar reporte | Una cita activa y $20.000 estimados | Cita cancelada; 1 activa; $20000 COP | Aprobado |

## Evidencia

[Registro de consola](evidencias/evidencia-pruebas.txt).

## Conclusión

Los seis casos dieron el resultado esperado en la copia local probada. Falta repetir las pruebas en la versión definitiva de GitHub con Java 27 para confirmar que coincide con esta copia. Estas pruebas no garantizan ausencia de otros errores.
