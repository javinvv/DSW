# Personajes — Spring Boot + Spring Security

Gestión de personajes con registro, inicio de sesión y tres perfiles con permisos diferenciados.

## Requisitos
- Java 21, Maven (o IntelliJ), MySQL 8+

## Puesta en marcha
1. Ejecuta `personajes.sql` en MySQL Workbench (crea la BD y las tablas).
2. Ajusta `spring.datasource.username` y `spring.datasource.password` en `src/main/resources/application.properties`.
3. Ejecuta `PersonajesApplication.java`.
4. Abre `http://localhost:8080`.

Al arrancar, `DataSeeder` inserta (solo si no existen) los usuarios de prueba, las categorías y los personajes de ejemplo.

## Usuarios de prueba
| Usuario | Contraseña | Perfil |
|---------|------------|--------|
| `admin`  | `admin123`  | ADMIN  |
| `medium` | `medium123` | MEDIUM |
| `basic`  | `basic123`  | BASIC  |

Los usuarios que se registran desde la web empiezan como **BASIC**.

## Permisos
| Acción | Anónimo | BASIC | MEDIUM | ADMIN |
|--------|:-------:|:-----:|:------:|:-----:|
| Ver personajes | ✗ (→ login) | ✔ | ✔ | ✔ |
| Crear personaje | ✗ | ✗ | ✔ | ✔ |
| Editar / eliminar | ✗ | ✗ | solo los suyos | todos |
| Pasar a MEDIUM (Premium) | ✗ | ✔ | — | — |

Los personajes sin dueño (`owner` nulo) solo los puede modificar un ADMIN.

## Rutas
- `/` — inicio (vacío a propósito).
- `/catalogo` — catálogo de solo lectura con todos los personajes.
- `/personajes` — listado con búsqueda, filtro por categoría y orden.
- `/personajes/{id}` — detalle.
- `/personajes/nuevo`, `/personajes/{id}/editar`, `/personajes/{id}/eliminar` — CRUD (MEDIUM/ADMIN).
- `/premium` — el usuario BASIC pasa a MEDIUM.
- `/registration` — registro (nombre, email, contraseña y país).
- `/login` — iniciar sesión.
- `/users` — listado de usuarios (solo ADMIN).

## Header (diseño basado en el vídeo «Diccionario»)
- Sin sesión: botones **Registro** y **Entrar**.
- Con sesión: pestaña **Personajes**, y además **Usuarios** (solo ADMIN) o **⭐ Premium** (solo BASIC, para pasar a MEDIUM).
- A la derecha: **Usuario: (nombre)** y el botón **Salir**.

## Estructura
- `config`: `SecurityConfig` (reglas de acceso, login, logout, BCrypt) y `DataSeeder`.
- `models`: `Character`, `Category`, `User`, `Role`.
- `dto`: `RegisterForm`, `CharacterForm` (con validaciones).
- `repositories`, `services`, `controllers`, `templates`.
