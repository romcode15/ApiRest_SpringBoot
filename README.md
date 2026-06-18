# API REST Sakila - Spring Boot

## Descripción
Este proyecto consiste en el desarrollo de una API REST utilizando Spring Boot y Spring Data JPA, conectada a la base de datos Sakila de MySQL. La aplicación permite realizar un CRUD completo sobre la tabla **actor** y consultas sobre la tabla **film**, siguiendo una arquitectura por capas.

---

## Objetivo
Desarrollar una API REST conectada a la base de datos Sakila aplicando Spring Boot, Maven, JPA, arquitectura por capas, operaciones CRUD, consultas personalizadas, validaciones básicas y documentación mediante Swagger.

---

## Tecnologías utilizadas
- Java
- Spring Boot
- Maven
- Spring Web
- Spring Data JPA
- MySQL
- MySQL Driver
- Spring Boot DevTools
- Validation
- Springdoc OpenAPI (Swagger UI)
- WampServer
- phpMyAdmin
- Git
- GitHub

---

## Requisitos previos
- JDK 17 o superior (o la versión utilizada en el laboratorio)
- Maven
- WampServer
- Base de datos Sakila instalada en MySQL
- IDE (IntelliJ IDEA, Eclipse o Spring Tool Suite)

---

## Configuración de la base de datos
Configurar el archivo `application.properties` con los datos de conexión:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/sakila
spring.datasource.username=root
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
server.port=8080
```

> Si MySQL utiliza contraseña, reemplazar el valor correspondiente.

---

## Estructura del proyecto

```
src
├── controller
│   ├── ActorController.java
│   └── FilmController.java
├── entity
│   ├── Actor.java
│   └── Film.java
├── repository
│   ├── ActorRepository.java
│   └── FilmRepository.java
├── service
│   ├── ActorService.java
│   └── FilmService.java
├── exception
│   └── GlobalExceptionHandler.java
└── resources
    └── application.properties
```

---

## Endpoints de Actor

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | /api/actores | Listar todos los actores |
| GET | /api/actores/{id} | Buscar actor por ID |
| POST | /api/actores | Registrar actor |
| PUT | /api/actores/{id} | Actualizar actor |
| DELETE | /api/actores/{id} | Eliminar actor |
| GET | /api/actores/buscar?apellido= | Buscar actores por apellido |

---

## Endpoints de Film

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | /api/peliculas | Listar todas las películas |
| GET | /api/peliculas/{id} | Buscar película por ID |
| GET | /api/peliculas/buscar?titulo= | Buscar películas por título |

---

## Swagger
Una vez ejecutada la aplicación, acceder a:

http://localhost:8080/swagger-ui/index.html

---

## Ejemplos de solicitudes

### Registrar un actor
```json
{
  "firstName": "ROMEL",
  "lastName": "DANY"
}
```

### Actualizar un actor
```json
{
  "firstName": "ROMEL",
  "lastName": "BENITEZ"
}
```

### Buscar por apellido
```
GET /api/actores/buscar?apellido=BENITEZ
```

### Buscar película por título
```
GET /api/peliculas/buscar?titulo=LOVE
```

---

## Instrucciones para ejecutar el proyecto
1. Clonar el repositorio.
2. Importar el proyecto en el IDE.
3. Verificar la configuración de `application.properties`.
4. Iniciar WampServer y asegurarse de que MySQL esté activo.
5. Ejecutar la clase principal `SakilaApiApplication`.
6. Abrir Swagger en `http://localhost:8080/swagger-ui/index.html`.
7. Probar los endpoints disponibles.

---

## Autor
**Nombre del estudiante:** Tu nombre completo  
**Carrera:** Ingeniería en Tecnologías de la Información  
**Universidad:** Universidad de las Fuerzas Armadas ESPE  
**Año:** 2026
