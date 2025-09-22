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
