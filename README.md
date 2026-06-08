# Programación III - UTN - Backend en Java (Spring Boot)

Repositorio del Trabajo Práctico N°9 "Fundamentos de Spring" de la asignatura Programación III de la Tecnicatura Universitaria en Programación (UTN). Este proyecto evoluciona el modelo de dominio persistente (JPA) integrándolo en la arquitectura de **Spring Boot**, aplicando Inyección de Dependencias y buenas prácticas de desarrollo.

## Funcionalidades Implementadas

* **Migración a Spring Boot:** Incorporación de las entidades y repositorios en el ecosistema Spring, utilizando `Application Context` para la gestión del ciclo de vida de los Beans.
* **Patrón DTO (Data Transfer Object):** Desarrollo de una capa de DTOs (`Create`, `Dto`, `Edit`) para las entidades de Usuario, Producto, Categoría, Pedido y DetallePedido. Esto permite aislar la capa de persistencia (Entidades) de la capa de presentación/transferencia.
* **Inyección de Dependencias y Estereotipos:** Uso de anotaciones como `@Component` y el patrón Builder de Lombok para el manejo de dependencias e instanciación estructurada.
* **Carga de Datos Iniciales:** Implementación de la interfaz `CommandLineRunner` para instanciar e inyectar automáticamente 2 Usuarios, 3 Categorías, 10 Productos y 3 Pedidos (con sus detalles) al iniciar la aplicación.
* **Configuración por Properties:** Uso del archivo `application.properties` para configurar el puerto del servidor web embebido y habilitar la consola visual de la base de datos H2.

## Objetivo

Desarrollar un Sistema de Gestión de Pedidos que demuestre la comprensión profunda de la arquitectura Spring Boot. El foco está puesto en el desacoplamiento de componentes mediante DTOs, el uso de dependencias modernas y la correcta configuración del entorno de desarrollo.

## Estructura del Proyecto

El proyecto sigue una arquitectura en capas dentro de Spring Boot:

* `pedidos.entidades/` — Clases del modelo de dominio heredadas del TP8 (Base, Usuario, Pedido, Producto, Categoria, DetallePedido) adaptadas al nuevo ORM.
* `pedidos.enums/` — Enumeraciones mapeadas como texto (Estado, FormaPago, Rol).
* `pedidos.dtos/` — Subpaquetes aislados por entidad que contienen los Data Transfer Objects para controlar el flujo de información de entrada y salida.
* `pedidos.config/` — Contiene la clase `CargaDatosIniciales` que ejecuta el poblamiento de la base de datos en tiempo de arranque.
* `resources/application.properties` — Archivo central de configuración de Spring Boot y H2 Database.

## Tecnologías Utilizadas

* Java (JDK 17)
* Gradle (Gestión de dependencias)
* Spring Boot (Web, Data JPA, DevTools)
* H2 Database (Base de datos embebida en memoria)
* Lombok (Generación automática de código y patrón Builder)
* Apache NetBeans IDE 30

## Autor

**Nicolás A. Pannunzio** – Full Stack Developer & QA Automation 
🔗 [Perfil de LinkedIn](https://www.linkedin.com/in/nicolas-a-pannunzio-/)