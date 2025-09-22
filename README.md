# Microservicio de Clientes

## Requisitos
Java 17, Maven 3.9+, Docker opcional.

## Perfiles
- dev: H2 en memoria
- qa: mysql
- prd: Base de datos externa

```
SPRING_PROFILES_ACTIVE=dev|qa|prd
```

## Seguridad
Basic Auth con usuario y clave de variables de entorno.

## Swagger
`/swagger-ui/index.html`

## Ejecutar
```
mvn spring-boot:run
```

## Docker Compose
```
docker compose up -d --build
```

Arquitectura en capas: separación en controladores, servicios, repositorios y entidades, con interfaces para los servicios que permiten desacoplar la lógica de negocio de la infraestructura.

Persistencia con JPA/Hibernate: los clientes se almacenan en una base H2 (memoria o disco), configurable por perfil de entorno. Se habilitó la consola web de H2 para desarrollo.

Campos de auditoría: todas las entidades cuentan con trazabilidad automática (creadoEn, actualizadoEn, creadoPor, actualizadoPor).

Seguridad con Spring Security: autenticación básica HTTP con credenciales configurables por propiedades/variables de entorno, y uso de BCrypt para el cifrado de contraseñas.

Documentación con Swagger/OpenAPI: disponible en /swagger-ui/index.html para facilitar pruebas e integración.

Manejo de excepciones centralizado: a través de un @ControllerAdvice que gestiona errores de validación, recursos no encontrados y reglas de negocio.

Mensajería asíncrona con RabbitMQ: al dar de alta un cliente se publica un evento en una cola (clientes.alta) para posibilitar la integración con otros sistemas de forma desacoplada.

Esta mensajería puede activarse o desactivarse fácilmente mediante propiedades (app.mensajeria.enabled).

Perfiles de configuración (dev, qa, prd): cada entorno tiene su propio application-*.properties, permitiendo definir distintas conexiones de base de datos y comportamientos.
