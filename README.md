# Foro Hub API
![Java](https://img.shields.io/badge/Java-21-blue.svg)
![Springboot](https://img.shields.io/badge/SpringBoot-3.1.5-brightgreen.svg)
![MySql](https://img.shields.io/badge/MySQL-8.0-orange.svg)
![JWT](https://img.shields.io/badge/JWT-Authentication-purple.svg)

## Descripción del Proyecto
Foro Hub es una API REST desarrollada en Java con Spring Boot que simula el backend de un foro similar a Alura Latam. El proyecto se enfoca en la gestión de tópicos, permitiendo a los usuarios realizar operaciones CRUD completas con autenticación y autorización.

Este desafío forma parte del programa educativo y replica las funcionalidades básicas de un foro, implementando las mejores prácticas de desarrollo con Spring Framework.

## Funcionalidades Principales
La API permite a los usuarios autenticados:

- Crear nuevos tópicos

- Listar todos los tópicos disponibles

- Visualizar un tópico específico por ID

- Actualizar tópico existente

- Eliminar tópicos

## Tecnologías Utilizadas
- Java 21 - Lenguaje de programación

- Spring Boot 3 - Framework principal

- Spring Web

- Spring Data JPA

- Spring Security

- Spring Validation

- MySQL - Base de datos relacional

- JWT (JSON Web Tokens) - Autenticación y autorización

- Maven - Gestión de dependencias

- Lombok - Reducción de código boilerplate

- Flyway - Migraciones de base de datos

## Endpoints Principales

| Metodo | Endpoint      | Descripcion                  | Autenticacion |
|--------|---------------|------------------------------|---------------| 
| POST   | /topicos      | Crear un nuevo topico        | Requerida     |
| GET    | /topicos      | Listar los topicos           | Requerida     |
| GET    | /topicos/{id} | Obtener un topico especifico | Requerida     |
| PUT    | /topicos/{id} | Actualizar un topico         | Requerida     |
| DELETE | /topicos/{id} | Eliminar un topico           | Requerida     |
| POST   | /login        | Autenticar usuario           | Publica       |

## Estructura de un topico
<pre><code> {
  "id": 1,
  "titulo": "Duda sobre Spring Boot",
  "mensaje": "¿Cómo implementar autenticación JWT?",
  "fechaCreacion": "2024-01-15T10:30:00",
  "estatus": "ACTIVO",
  "usuario": "usuario123",
  "curso": "Spring Framework"
}</code></pre>

## Autenticación y Seguridad

La API implementa autenticación mediante JWT (JSON Web Tokens). Para acceder a los endpoints protegidos:

- Obtener token: POST /login con credenciales válidas

- Incluir token: En el header de las peticiones:
`Authorization: Bearer <tu-token-jwt>`