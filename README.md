# Actividad: Hashing y Seguridad
Este proyecto es una actividad de la materia **Programación** de la **Universidad Tecnológica Nacional (UTN)**, centrada en el estudio y aplicación de algoritmos de hashing.

## Tecnologías utilizadas
* **Java 21**
* **Spring Boot 3.4.1**
* **Spring Security** (MessageDigest, BCrypt y Argon2)
* **Maven** (Gestor de dependencias)

## Contenidos
- **Comparativa de algoritmos:** Análisis de MD5 (determinismo), BCrypt (costo/rendimiento) y Argon2 (modernidad).
- **Salt & Pepper:** Implementación manual para entender la seguridad en la persistencia de datos.
- **Análisis de Rendimiento:** Pruebas con diferentes Log Rounds en BCrypt.

## Cómo ejecutarlo
1. Clonar el repositorio.
2. Asegurarse de tener configurado Java 21.
3. Ejecutar desde la terminal:
   ```bash
   mvn spring-boot:run
