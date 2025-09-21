# API Discografía - Felipe Vergara

Este proyecto corresponde a la Evaluación Final de la asignatura **Programación Web Service** en IPLACEX.  
Implementa una API REST con **Spring Boot** y **MongoDB Atlas** para gestionar discos musicales.

## Tecnologías utilizadas
- Java 17
- Spring Boot 3.3.2
- Spring Data MongoDB
- Gradle
- Docker (multistage)
- Render (despliegue en Virginia - US East)

## Endpoints principales
- `GET /` → Mensaje de bienvenida ("Discografía API lista")
- `POST /api/disco` → Crear un disco
- `GET /api/discos` → Listar discos
- `GET /api/disco/{id}` → Obtener disco por id
- `PUT /api/disco/{id}` → Actualizar disco
- `DELETE /api/disco/{id}` → Eliminar disco

## Configuración
El proyecto utiliza variables de entorno para la conexión:
- `MONGODB_URI`
- `DB_NAME=discografia-db`
- `PORT=8080`

Ejemplo de ejecución local:
```bash
.\gradlew.bat bootRun
