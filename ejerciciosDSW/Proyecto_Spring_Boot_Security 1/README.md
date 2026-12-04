# SecurePortal — Spring Boot MVC + Spring Security
Aplicación web con página pública, registro, inicio/cierre de sesión, panel privado y zona de administración.

## Requisitos
Java 17+ y Maven 3.6+.

## Ejecutar
1. Descomprime el ZIP y abre la carpeta `Proyecto_Spring_Boot_Security` como proyecto Maven en IntelliJ IDEA, Eclipse o Spring Tool Suite.
2. Espera a que Maven descargue dependencias.
3. Ejecuta `es.proyecto.seguridad.SeguridadApplication` o `mvn spring-boot:run`.
4. Abre http://localhost:8080.
5. Registra una cuenta (mínimo 3 caracteres de usuario y 8 de contraseña) e inicia sesión.

Los usuarios creados desde la web reciben `ROLE_USER`. El formulario nunca permite asignarse permisos de administrador.

## Probar ADMIN
Para una prueba local, modifica el rol de una cuenta en H2 mediante SQL:
`UPDATE APP_USERS SET ROLE='ROLE_ADMIN' WHERE USERNAME='tu_usuario';`
Después reinicia sesión. `/admin` solo permite el rol `ROLE_ADMIN`.

Base de datos H2 persistente: `./data/seguridaddb`.

## Capas
- Presentación: `controller/`, `templates/`, `static/css/`.
- Servicio: `service/`.
- Persistencia: `repository/`.
- Datos: `model/`.
- Seguridad transversal: `config/SecurityConfig.java`.

Las contraseñas se guardan usando BCrypt. Spring Security gestiona el login, logout, protección CSRF y permisos. Es un proyecto académico de demostración, no listo para producción pública.
