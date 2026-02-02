# 🚀 Enterprise URL Shortener

![Java](https://img.shields.io/badge/Java-17-orange) ![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2-green) ![Status](https://img.shields.io/badge/Status-Completed-success)

Un acortador de URLs profesional desarrollado con **Java 17** y **Spring Boot**, diseñado demostrando las mejores prácticas de desarrollo backend empresarial. Incluye una interfaz moderna y documentación automática.

## ✨ Características Principales

- **Arquitectura Robusta**: Diseño limpio y escalable basado en servicios.
- **Frontend Premium**: Interfaz moderna con *Glassmorphism* y modo oscuro (HTML5/CSS3/JS).
- **Generación Dinámica**: El sistema adapta automáticamente las URLs cortas al host (Local/Cloud).
- **Documentación OpenAPI**: Integración completa con Swagger UI para pruebas interactivas.
- **Persistencia Eficiente**: Uso de H2 (In-Memory) para despliegues ultra-rápidos y testeo.
- **Tracking**: Contador de visitas en tiempo real para cada enlace.

## 🛠️ Tech Stack

- **Core**: Java 17, Spring Boot 3.2.2
- **Data**: Spring Data JPA, Hibernate, H2 Database
- **API Docs**: SpringDoc OpenApi 3.0 (Swagger)
- **Frontend**: Vanilla JS, CSS3 Variables, Glassmorphism Design
- **Tools**: Maven, Lombok

## 🚀 Cómo Ejecutar

### Prerrequisitos
- Java 17 o superior
- Maven (Opcional, wrapper incluido)

### Pasos
1. Clona el repositorio:
   ```bash
   git clone https://github.com/tu-usuario/url-shortener.git
   ```
2. Ejecuta la aplicación:
   ```bash
   ./mvnw spring-boot:run
   ```
3. ¡Listo! Accede a:
   - **Web App**: [http://localhost:8080](http://localhost:8080)
   - **Swagger Docs**: [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)
   - **H2 Console**: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)

### Despliegue en la Nube (Recomendado)
Este proyecto incluye un `Dockerfile` para facilitar el despliegue.
1. Sube este código a GitHub.
2. Crea una cuenta en **Railway.app** o **Render.com**.
3. Conecta tu repositorio.
4. ¡El sistema detectará el Dockerfile y desplegará tu API automáticamente!

> **Nota**: No usar Vercel/Netlify, ya que son para static/frontend sites. Este backend requiere un entorno Java containerizado.

## 📸 Capturas

*Aquí puedes añadir una captura de tu interfaz web y de Swagger UI.*

---
Desarrollado por **Franklin Jiménez Santana** como parte de su portafolio Java Enterprise.
