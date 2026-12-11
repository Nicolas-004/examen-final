# 01. Planeación — Agenda Barbería

Universidad Francisco de Paula Santander Ocaña | Ingeniería de Sistemas | Programación I | 2026

## Nombre, problema y objetivo

Nuestro proyecto se llama Agenda Barbería. Surgió de la necesidad de organizar las citas de una barbería sin depender de anotaciones dispersas o mensajes. Estos métodos pueden ocasionar confusiones y cruces de horarios.

**Objetivo general:** desarrollar un prototipo en Java que permita registrar clientes y barberos, administrar citas y consultar un reporte, aplicando programación orientada a objetos y arquitectura multicapa.

## Usuarios y alcance

El usuario directo es el encargado de la barbería, quien maneja el menú de consola. Los clientes y barberos son participantes del negocio representados en el sistema, no usuarios con cuentas independientes.

Incluimos registro y consulta de clientes y barberos, consulta de servicios, agendamiento, listado, reprogramación, cancelación y reporte de citas activas e ingresos estimados. Se validan los datos y los cruces de horarios.

No incluimos base de datos, pagos, cuentas de usuario, reservas por Internet, interfaz gráfica ni notificaciones. Los datos permanecen en memoria durante la ejecución.

## Integrantes y responsabilidades

| Integrante | Código | Aporte confirmado |
|---|---|---|
| José Alejandro Quintero | 0192758 | Idea principal, estructura inicial, primeras clases y primer commit. |
| Delio Nicolás Arcila | 0192721 | Continuación del desarrollo y segunda etapa del programa. |
| Darwin Jair Vásquez | 0192719 | Etapa final y finalización del programa. |

Los tres deben participar en la documentación, revisión y sustentación. La distribución documental individual queda por confirmar con el equipo.

## Cronograma

Cronograma propuesto para organizar y verificar la entrega. Las fechas históricas de desarrollo deben contrastarse con los commits; no se presentan como fechas reales confirmadas.

| Actividad | Responsable | Fecha o plazo propuesto |
|---|---|---|
| Definir idea y estructura inicial | José | Primera etapa; fecha según primer commit |
| Continuar implementación | Delio | Segunda etapa; fecha según commits |
| Completar funcionalidades | Darwin | Tercera etapa; fecha según commits |
| Revisar UML, requisitos y README | Equipo (propuesto) | 10/12/2026 |
| Verificar pruebas y publicar documentación | Equipo (propuesto) | 10/12/2026 |
| Preparar demostración | Equipo (propuesto) | Antes de la sustentación |

## Riesgos principales

| Riesgo | Probabilidad | Impacto | Acción preventiva |
|---|---|---|---|
| Conflictos al integrar cambios | Alta | Alto | Trabajar sobre el repositorio correcto y revisar cambios antes de subirlos. |
| Errores en fechas y horarios | Media | Alto | Validar fechas y probar citas consecutivas y cruzadas. |
| Falta de tiempo | Alta | Alto | Priorizar funcionalidades y entregables obligatorios. |
| Pérdida de datos al cerrar | Alta | Medio | Informar que el almacenamiento es temporal. |
| Diferencias entre código y UML | Media | Alto | Revisar el diagrama contra la versión final. |
| Diferencias entre versiones de Java | Media | Medio | Compilar y probar con el JDK del equipo. |

[Volver al README](../README.md)
