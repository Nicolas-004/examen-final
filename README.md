# Agenda Barbería

### Sistema de gestión de citas para barberías

**Universidad Francisco de Paula Santander Ocaña**  
**Carrera:** Ingeniería de Sistemas  
**Asignatura:** Programación I  
**Actividad:** Proyecto final  
**Año:** 2026

---

## 1. Nombre del proyecto

Agenda Barbería — Sistema de gestión y organización de citas para barberías.

## 2. Descripción del proyecto

Agenda Barbería es un programa desarrollado en Java que permite gestionar las citas de una barbería de una manera sencilla y organizada.

El programa cuenta con un menú de opciones mediante el cual se pueden registrar clientes y barberos, consultar los servicios disponibles, agendar citas, reprogramarlas, cancelarlas y generar reportes.

Para su desarrollo aplicamos los conocimientos adquiridos durante el semestre de Programación I, utilizando la programación orientada a objetos, estructuras de control, colecciones, manejo de excepciones y arquitectura multicapa.

## 3. Problema identificado

Actualmente, algunas barberías organizan sus citas mediante cuadernos, anotaciones o mensajes de WhatsApp. Aunque estos métodos pueden funcionar, también pueden generar problemas como la pérdida de información, la confusión de horarios y la asignación de varias citas a un mismo barbero.

Identificamos esta situación como una oportunidad para desarrollar un programa que permita organizar mejor la información y facilitar la administración de las citas.

## 4. Solución propuesta

Nuestra propuesta consiste en desarrollar un sistema en Java que permita administrar las citas de una barbería mediante un menú de consola.

Con este programa buscamos facilitar el trabajo del encargado de la barbería, permitiéndole registrar y consultar información, organizar los horarios y evitar conflictos entre las citas.

El objetivo principal es desarrollar un prototipo que responda a una necesidad de un negocio real, aplicando los conocimientos adquiridos durante el semestre.

## 5. Integrantes y responsabilidades

| Nombre completo | Código estudiantil |
|---|---|
| José Alejandro Quintero | 0192758 |
| Delio Nicolás Arcila | 0192721 |
| Darwin Jair Vásquez | 0192719 |

El proyecto se organizó de manera grupal, teniendo en cuenta las diferentes actividades necesarias para el desarrollo del sistema.

Las responsabilidades del equipo comprenden:

- Análisis del problema y los requisitos.
- Desarrollo de las clases y objetos.
- Implementación de la lógica del negocio.
- Desarrollo del menú de interacción.
- Integración del código fuente.
- Validaciones y pruebas del programa.
- Elaboración de la documentación.
- Control de versiones mediante Git y GitHub.

La distribución individual de estas responsabilidades se complementará con los aportes de cada integrante registrados en GitHub.

## 6. Funcionalidades principales

El sistema cuenta con las siguientes funcionalidades:

| Código | Funcionalidad | Descripción |
|---|---|---|
| RF-01 | Registrar clientes | Permite ingresar la información de los clientes de la barbería. |
| RF-02 | Registrar barberos | Permite registrar los barberos que prestan los servicios. |
| RF-03 | Consultar información | Permite visualizar los clientes, barberos y servicios disponibles. |
| RF-04 | Agendar citas | Permite asignar una cita a un cliente con un barbero, servicio, fecha y hora. |
| RF-05 | Consultar citas | Permite visualizar las citas registradas en el sistema. |
| RF-06 | Reprogramar citas | Permite modificar la programación de una cita. |
| RF-07 | Cancelar citas | Permite cancelar una cita registrada anteriormente. |
| RF-08 | Generar reportes | Permite consultar un resumen de las citas del sistema. |

### Requisitos no funcionales

| Código | Requisito | Descripción |
|---|---|---|
| RNF-01 | Facilidad de uso | El programa debe contar con un menú sencillo y comprensible. |
| RNF-02 | Organización | El código debe estar separado por clases, paquetes y responsabilidades. |
| RNF-03 | Validación de datos | El sistema debe controlar las entradas incorrectas y mostrar mensajes comprensibles. |
| RNF-04 | Mantenimiento | La estructura del programa debe facilitar futuras modificaciones. |
| RNF-05 | Compatibilidad | El programa debe poder compilarse y ejecutarse en el entorno de Java utilizado para el proyecto. |

## 7. Arquitectura utilizada

Para el desarrollo del proyecto utilizamos una arquitectura multicapa, con el propósito de mantener el código organizado y evitar que todas las funcionalidades estén dentro de una sola clase.

Cada capa cumple una responsabilidad diferente dentro del programa.

### Capa model

Contiene las clases que representan las entidades principales del negocio.

- Persona.java
- Cliente.java
- Barbero.java
- Servicio.java
- Cita.java

### Capa repository

Se encarga de almacenar, buscar y recuperar la información utilizada por el programa.

- ClienteRepository.java
- BarberoRepository.java
- CitaRepository.java

### Capa service

Contiene la lógica del negocio, las validaciones y las operaciones relacionadas con la gestión de las citas.

- AgendaService.java

### Capa view

Se encarga de mostrar el menú, recibir los datos ingresados por el usuario y presentar los resultados.

- Menu.java

### Capa app

Contiene la clase principal que inicia el programa y conecta sus componentes.

- Main.java

### Conceptos de programación aplicados

Durante el desarrollo del proyecto aplicamos los siguientes conceptos:

- Programación orientada a objetos.
- Clases y objetos.
- Encapsulamiento.
- Herencia.
- Sobrescritura de métodos.
- Constructores.
- Métodos reutilizables.
- Condicionales.
- Estructuras repetitivas.
- Colecciones ArrayList.
- Manejo de excepciones mediante try/catch.
- Validación de datos.
- Relaciones entre clases.

La herencia se representa principalmente mediante la clase Persona, de la cual heredan las clases Cliente y Barbero.

## 8. Tecnologías y herramientas utilizadas

| Tecnología | Uso dentro del proyecto |
|---|---|
| Java | Lenguaje de programación utilizado. |
| JDK 27 | Entorno de Java utilizado para el desarrollo. |
| Visual Studio Code | Editor utilizado para desarrollar el código. |
| Git | Control de versiones del proyecto. |
| Git Bash | Ejecución de comandos y gestión del repositorio. |
| GitHub | Almacenamiento del código y trabajo colaborativo. |
| Markdown | Elaboración de la documentación. |
| UML | Representación de las clases y sus relaciones. |
| Graphviz | Representación y edición del diagrama de clases. |

### Versión de Java

La versión instalada en el equipo utilizado para la entrega es Java 27.

```text
java version "27" 2026-09-15
Java(TM) SE Runtime Environment
Java HotSpot(TM) 64-Bit Server VM
```

## 9. Estructura del proyecto

La estructura prevista para la entrega final del repositorio es la siguiente:

```text
examen-final/
│
├── src/
│   ├── app/
│   │   └── Main.java
│   │
│   ├── model/
│   │   ├── Persona.java
│   │   ├── Cliente.java
│   │   ├── Barbero.java
│   │   ├── Servicio.java
│   │   └── Cita.java
│   │
│   ├── repository/
│   │   ├── ClienteRepository.java
│   │   ├── BarberoRepository.java
│   │   └── CitaRepository.java
│   │
│   ├── service/
│   │   └── AgendaService.java
│   │
│   └── view/
│       └── Menu.java
│
├── docs/
│   ├── 01-planeacion.md
│   ├── 02-requisitos-y-analisis.md
│   ├── 03-diseno-y-arquitectura.md
│   ├── 04-pruebas.md
│   ├── 05-mantenimiento.md
│   │
│   ├── uml/
│   │   ├── diagrama-clases.dot
│   │   └── diagrama-clases.png
│   │
│   └── evidencias/
│       └── evidencia-pruebas.txt
│
├── .gitignore
└── README.md
```

El programa está compuesto por 11 clases Java distribuidas en cinco paquetes principales.

## 10. Instrucciones para compilar y ejecutar

### Requisitos previos

Para ejecutar el programa es necesario contar con:

- JDK de Java instalado.
- Git instalado.
- Visual Studio Code o una terminal.
- Código fuente del proyecto.

### Paso 1. Clonar el repositorio

Abrir Git Bash y ejecutar el siguiente comando:

```bash
git clone https://github.com/Nicolas-004/examen-final.git
```

### Paso 2. Ingresar a la carpeta del proyecto

```bash
cd examen-final
```

### Paso 3. Verificar la instalación de Java

```bash
java -version
javac -version
```

### Paso 4. Compilar el programa

Desde Git Bash ejecutar:

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
```

### Paso 5. Ejecutar el programa

```bash
java -cp out app.Main
```

Después de ejecutar el comando aparecerá el menú principal del sistema.

También se puede ejecutar desde Visual Studio Code abriendo el archivo Main.java y seleccionando la opción Run, siempre que se tengan instaladas las extensiones correspondientes de Java.

## 11. Ejemplo de uso

Para comprender el funcionamiento del programa podemos utilizar el siguiente ejemplo.

### Registro del cliente

- Nombre: Carlos Pérez.
- Teléfono: 3001234567.

### Registro del barbero

- Nombre: Andrés Martínez.

### Selección del servicio

| Servicio | Precio |
|---|---:|
| Corte clásico | $20.000 COP |
| Degradado | $25.000 COP |
| Barba | $15.000 COP |

### Agendamiento de la cita

- Cliente: Carlos Pérez.
- Barbero: Andrés Martínez.
- Servicio: Degradado.
- Fecha: una fecha futura válida.
- Hora: 10:00 a. m.
- Valor del servicio: $25.000 COP.

Después de registrar los datos solicitados por el programa, el usuario puede consultar la cita y, si es necesario, reprogramarla o cancelarla.

Este ejemplo permite representar una situación que podría presentarse normalmente en una barbería.

## 12. Diagrama UML de clases

El diagrama UML permite representar gráficamente la estructura del programa, mostrando las clases, atributos, métodos y relaciones que existen entre ellas.

Para nuestro proyecto se realizó un diagrama que representa las 11 clases y las cinco capas que conforman el sistema.

### Diagrama de clases

![Diagrama UML de Agenda Barbería](docs/uml/diagrama-clases.png)

### Archivos del diagrama

- [Ver diagrama UML en imagen](docs/uml/diagrama-clases.png)
- [Consultar diagrama UML editable](docs/uml/diagrama-clases.dot)

El formato editable permite realizar modificaciones al diseño en caso de que se agreguen nuevas clases o funcionalidades al programa.

## 13. Estado actual del proyecto

El código fuente del proyecto se encuentra desarrollado y publicado en GitHub.

El sistema cuenta con las funcionalidades principales relacionadas con el registro de información y la administración de citas.

### Pruebas del sistema

Se prepararon seis casos de prueba para comprobar el funcionamiento del programa y sus validaciones.

| Código | Caso de prueba | Resultado esperado |
|---|---|---|
| CP-01 | Agendar una cita correctamente | La cita queda registrada. |
| CP-02 | Ingresar una fecha inválida | El sistema rechaza la fecha incorrecta. |
| CP-03 | Agendar al finalizar otra cita | El sistema permite registrar la nueva cita. |
| CP-04 | Agendar citas con horarios cruzados | El sistema rechaza la operación. |
| CP-05 | Buscar una cita inexistente | El sistema muestra un mensaje de error. |
| CP-06 | Cancelar una cita y consultar el reporte | El reporte refleja la cancelación. |

Los resultados obtenidos durante las pruebas y las evidencias correspondientes se encuentran documentados en los siguientes archivos, una vez incorporados al repositorio:

- [Plan y resultados de pruebas](docs/04-pruebas.md)
- [Evidencias de ejecución](docs/evidencias/evidencia-pruebas.txt)

La comprobación definitiva debe realizarse sobre la versión final del repositorio utilizando el entorno de Java 27.

### Documentación del SDLC

La documentación del ciclo de vida del desarrollo de software se organizará en los siguientes archivos:

| Documento | Contenido |
|---|---|
| [Planeación](docs/01-planeacion.md) | Problema, objetivos, alcance, responsabilidades, cronograma y riesgos. |
| [Requisitos y análisis](docs/02-requisitos-y-analisis.md) | Requisitos funcionales, no funcionales, historias de usuario y reglas del negocio. |
| [Diseño y arquitectura](docs/03-diseno-y-arquitectura.md) | Arquitectura multicapa, UML y explicación de la implementación. |
| [Pruebas](docs/04-pruebas.md) | Casos de prueba, resultados y evidencias. |
| [Mantenimiento](docs/05-mantenimiento.md) | Limitaciones, mejoras futuras y aprendizajes. |

### Repositorio del proyecto

[Consultar repositorio de Agenda Barbería en GitHub](https://github.com/Nicolas-004/examen-final)

## 14. Limitaciones y mejoras futuras

### Limitaciones actuales

Aunque el programa cuenta con las funcionalidades principales, presenta algunas limitaciones debido a que corresponde a un prototipo académico.

- Funciona mediante un menú de consola.
- La información se almacena temporalmente en memoria.
- Los datos registrados se pierden al cerrar el programa.
- No cuenta con una base de datos.
- No dispone de una interfaz gráfica.
- No permite realizar reservas por Internet.
- No cuenta con un sistema de notificaciones.

### Mejoras futuras

En una próxima versión del programa nos gustaría implementar las siguientes mejoras:

1. Incorporar una base de datos para almacenar la información permanentemente.
2. Desarrollar una interfaz gráfica para facilitar el uso del sistema.
3. Permitir que los clientes puedan agendar citas por Internet.
4. Implementar recordatorios de citas mediante mensajes.
5. Agregar un sistema de usuarios y contraseñas.
6. Permitir la administración de horarios laborales de los barberos.
7. Incorporar reportes de ingresos y servicios realizados.

Estas mejoras permitirían que el programa se acercara más a un sistema utilizado en una barbería real.

## 15. Fuentes y recursos

Para el desarrollo y la documentación del proyecto se tuvieron en cuenta los conocimientos adquiridos durante el semestre y los lineamientos establecidos por el profesor.

### Material académico

- Lineamientos del examen final de Programación I.
- Material de clase de Programación I.
- Conceptos de programación orientada a objetos.
- Conceptos del ciclo de vida del desarrollo de software (SDLC).

### Recursos de referencia técnica

- [Documentación oficial de Java](https://docs.oracle.com/en/java/)
- [Documentación oficial de Git](https://git-scm.com/doc)
- [Documentación oficial de GitHub](https://docs.github.com/)
- [Visual Studio Code](https://code.visualstudio.com/)
- [Graphviz](https://graphviz.org/)

### Uso de inteligencia artificial

Durante el desarrollo del proyecto utilizamos ChatGPT como herramienta de apoyo para identificar y corregir algunos errores menores que se presentaron en el código. También se utilizó como apoyo en la revisión del programa, la integración del código, la preparación del README, el diagrama UML y la documentación de las pruebas.

## Conclusiones

Con el desarrollo de Agenda Barbería buscamos aplicar los conocimientos adquiridos durante el semestre de Programación I en una situación relacionada con un negocio real.

El proyecto nos permitió comprender la importancia de la programación orientada a objetos, la organización del código por capas, la validación de datos y el manejo de errores.

También nos permitió trabajar con herramientas como Git y GitHub, las cuales son importantes para mantener un control de los cambios y facilitar el trabajo en equipo.

Consideramos que este proyecto es una base para continuar aprendiendo y desarrollar sistemas más completos en el futuro.

---

**Agenda Barbería**

Proyecto académico de Programación I.

Universidad Francisco de Paula Santander Ocaña.

Ingeniería de Sistemas — 2026.