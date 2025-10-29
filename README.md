# Backend Gestor de Prospectos

Este proyecto es el backend de **Gestor de Prospectos**, desarrollado con **Spring Boot 3** (Java 21, MySQL 8). Proporciona una API REST para el manejo de prospectos, usuarios, roles y documentos.

## 🚀 Requisitos previos
- Java 21 o superior
- Maven 3.9 o superior
- MySQL 8 (o compatible)

## 📦 Instalación del proyecto

1. Clona el repositorio:

```bash
git clone https://github.com/CAIR21/backend-gestor.git
cd backend-gestor
```

2. Instala las dependencias de Maven:

```bash
mvn clean install
```

3. Configura las variables de conexión en `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/prospectosdb?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=
```

4. Se inicializan los roles y el primer usuario automáticamente al arrancar el servidor (se genera un usuario admin con contraseña `123`).

5. Ejecuta el proyecto:

```bash
mvn spring-boot:run
```

- El servidor correrá en http://localhost:8080

## 🛠️ Endpoints principales
- `/api/v1/prospectos` - Gestión de prospectos
- `/api/v1/usuarios` - Gestión de usuarios
- `/api/v1/roles` - Gestión de roles
- `/api/v1/login` - Autenticación

## 🛠️ Comandos útiles

```bash
mvn clean install      # Compila y empaqueta el proyecto
mvn spring-boot:run   # Ejecuta el servidor
```