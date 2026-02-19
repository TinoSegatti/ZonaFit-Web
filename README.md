# ZonaFit - Sistema de Gestión de Gimnasio

Aplicacion web desarrollada con Spring Boot, JSF y PrimeFaces que permite gestionar clientes de un gimnasio con persistencia en base de datos MySQL.

## Descripcion

Este proyecto tiene algo que lo diferencia del resto: implementa **dos interfaces de usuario** para la misma logica de negocio. Una version web construida con **JSF + PrimeFaces** accesible desde el navegador, y una version de escritorio con **Swing** que comparte exactamente el mismo servicio y repositorio.

La arquitectura sigue el mismo patron de capas de los proyectos anteriores, pero la capa web usa JSF (JavaServer Faces) en lugar de JSP o JavaFX:

- **Modelo**: `Cliente` (entidad JPA con Lombok + `@EqualsAndHashCode`).
- **Repositorio**: `ClienteRepositorio` (CRUD automatico con Spring Data JPA).
- **Servicio**: `IClienteServicio` + `ClienteServicio` (logica de negocio compartida por ambas UIs).
- **Controlador web**: `IndexControlador` (controlador JSF con `@ViewScoped` y AJAX con PrimeFaces).
- **Interfaz desktop**: `ZonaFitForma` (formulario Swing con `JTable` y `DefaultTableModel`).
- **Vista web**: `index.xhtml` (pagina JSF con componentes PrimeFaces).

## Caracteristicas principales

- Tabla de clientes con CRUD completo (agregar, editar, eliminar).
- Dialogo modal para agregar y editar clientes sin recargar la pagina (AJAX).
- Dialogo de confirmacion antes de eliminar un cliente.
- Notificaciones emergentes (p:growl) al agregar, modificar o eliminar.
- Version de escritorio Swing con JTable, validacion de campos y JOptionPane.
- Logger con SLF4J para trazabilidad de operaciones en consola.
- Persistencia en MySQL: los datos se mantienen entre ejecuciones.

## Estructura del proyecto

```text
ZonaFit2/
├── pom.xml                                             # Dependencias Maven (Spring Boot, JoinFaces, PrimeFaces, JPA, MySQL)
├── src/
│   └── main/
│       ├── java/p/zona_fit/
│       │   ├── ZonaFitWeb.java                         # Punto de entrada - levanta Tomcat embebido
│       │   ├── modelo/
│       │   │   └── Cliente.java                        # Entidad JPA con Lombok
│       │   ├── repositorio/
│       │   │   └── ClienteRepositorio.java             # CRUD automatico (JpaRepository)
│       │   ├── servicio/
│       │   │   ├── IClienteServicio.java               # Interfaz de negocio
│       │   │   └── ClienteServicio.java                # Implementacion del servicio
│       │   ├── controlador/
│       │   │   └── IndexControlador.java               # Controlador JSF con @ViewScoped
│       │   └── gui/
│       │       └── ZonaFitForma.java                   # Interfaz desktop Swing (alternativa)
│       └── resources/
│           ├── application.properties                  # Configuracion Spring Boot y MySQL
│           └── META-INF/resources/
│               └── index.xhtml                         # Vista JSF con componentes PrimeFaces
```

## Tecnologias utilizadas

- **Java 21**
- **Spring Boot 3.1.2** con Spring Data JPA
- **JSF (Jakarta Faces)** como framework web del servidor
- **PrimeFaces** como libreria de componentes UI (tablas, dialogos, menus, AJAX)
- **JoinFaces 5.1.2** para integrar JSF + PrimeFaces con Spring Boot
- **Swing** para la version de escritorio (alternativa a la web)
- **Hibernate** como implementacion de JPA
- **MySQL** como base de datos relacional
- **Lombok** para eliminar codigo boilerplate
- **SLF4J + Logback** para logging
- **Maven** para la gestion de dependencias

## Conceptos demostrados

- **JSF vs JSP**: JSF es un framework de componentes con estado en el servidor; JSP solo genera HTML. PrimeFaces extiende JSF con componentes ricos.
- **`@ViewScoped`**: el bean JSF vive mientras el usuario este en la misma vista (mas tiempo que `@RequestScoped`, menos que `@SessionScoped`).
- **`@PostConstruct`**: inicializa el controlador justo despues de que Spring inyecta las dependencias.
- **AJAX parcial en JSF**: `p:commandButton` con `update="..."` recarga solo un fragmento de la pagina, no toda.
- **`PrimeFaces.current().ajax().update()`**: fuerza la actualizacion de componentes especificos desde Java.
- **`f:setPropertyActionListener`**: asigna el objeto de la fila seleccionada al bean sin escribir codigo Java.
- **`p:confirmDialog`**: dialogo de confirmacion nativo de PrimeFaces.
- **JTable con DefaultTableModel**: tabla Swing con modelo personalizado que bloquea la edicion directa de celdas.
- **`MouseAdapter`**: listener de eventos de raton para detectar el clic en una fila de la JTable.
- **Misma capa de servicio para dos UIs**: `IClienteServicio` es usado tanto por el controlador JSF como por el formulario Swing.

## Requisitos previos

- Java JDK 21+
- Maven 3.8+
- MySQL Server en ejecucion (puerto 3306)

## Configuracion de la base de datos

Crear la base de datos en MySQL:

```sql
CREATE DATABASE zona_fit_db;
```

Editar `src/main/resources/application.properties` con las credenciales de tu MySQL:

```properties
spring.datasource.username=root
spring.datasource.password=TU_PASSWORD
```

La tabla `cliente` se debe crear manualmente (o cambiar `ddl-auto=none` a `ddl-auto=update` para que Hibernate la genere).

## Como ejecutar el proyecto

### Desde IntelliJ IDEA

1. Abrir la carpeta `ZonaFit2` como proyecto Maven.
2. Esperar que Maven descargue las dependencias.
3. Ejecutar `ZonaFitWeb.java`.
4. Abrir el navegador en `http://localhost:8080`.

### Desde linea de comandos

```bash
cd ZonaFit2
mvn spring-boot:run
```

Luego abrir el navegador en `http://localhost:8080`.

## Flujo de uso (version web)

1. Al abrir la aplicacion se carga la lista de clientes desde la BD.
2. **Agregar**: click en "Nuevo Cliente" en el menu → se abre el dialogo → completar campos → click Guardar.
3. **Editar**: click en el boton "Editar" de la fila → se abre el dialogo con los datos pre-cargados → modificar → click Guardar.
4. **Eliminar**: click en "Eliminar" → se abre el dialogo de confirmacion → click Si.
5. **Inicio**: refresca la tabla desde la BD.

## Posibles mejoras futuras

- Agregar paginacion a la tabla de clientes con `p:paginator`.
- Implementar busqueda por nombre o apellido con filtros en el `p:dataTable`.
- Agregar validacion de formato para el campo membresia (solo numeros positivos).
- Activar la version Swing y crear un launcher que permita elegir entre web y desktop.
- Implementar tests unitarios para la capa de servicio con JUnit y Mockito.

---
