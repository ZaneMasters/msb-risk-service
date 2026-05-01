# Microservicio B: Risk Service (Mock)

Este proyecto es un microservicio desarrollado con [Quarkus](https://quarkus.io/) para simular un sistema de análisis de riesgo crediticio. aplicando las mejores prácticas de desarrollo backend.

## Características Principales

*   **Arquitectura Reactiva:** Utiliza *Mutiny* y *RESTEasy Reactive* para procesar las peticiones asíncronamente y simular la latencia sin bloquear los hilos principales (*worker threads*).
*   **Java Records:** Uso de la sintaxis moderna de Java (Java 25) para DTOs inmutables.
*   **Validación de Entrada:** Validación estricta con `Hibernate Validator` para mitigar ataques como la Inyección SQL y prevenir el procesamiento de información inválida (ej. `cedula` debe contener únicamente números).
*   **CORS Seguro:** Configurado para aceptar peticiones provenientes del Frontend local en React (`http://localhost:3000` o `http://localhost:5173`) así como de un dominio de producción.
*   **Documentación OpenAPI:** Exposición autogenerada de endpoints en formato Swagger.
*   **Pruebas Unitarias:** Cobertura de la lógica de negocio y endpoints con `QuarkusTest` y `RestAssured`.

## Requisitos

*   JDK 25 (o JDK 17+ ajustando la versión en el pom.xml).
*   Maven 3.8.1+.

## Configuración y Variables de Entorno

Las latencias de los endpoints se pueden ajustar desde el archivo `src/main/resources/application.properties`:

```properties
risk.service.latency.score=2000
risk.service.latency.debts=1500
```

## Endpoints de la API

La API se expone en la ruta base `/api/v1/risks`.

### 1. Obtener Score de Riesgo
**GET** `/api/v1/risks/{cedula}/score`
- **Descripción:** Genera un puntaje aleatorio (0 a 100).
- **Latencia:** Simulada (aprox. 2.0 segundos).
- **Respuesta (200 OK):**
```json
{
  "cedula": "123456789",
  "score": 85
}
```

### 2. Obtener Lista de Deudas
**GET** `/api/v1/risks/{cedula}/debts`
- **Descripción:** Genera una lista aleatoria de deudas asociadas a una cédula.
- **Latencia:** Simulada (aprox. 1.5 segundos).
- **Respuesta (200 OK):**
```json
{
  "cedula": "123456789",
  "debts": [
    {
      "entityName": "Banco Nacional",
      "totalAmount": 4500.50,
      "monthlyPayment": 450.05
    }
  ]
}
```

## Ejecución del Proyecto en Desarrollo

Para ejecutar el servicio localmente en modo desarrollo (con recarga automática):

```bash
./mvnw compile quarkus:dev
```

Una vez levantado, puedes acceder a la interfaz de Swagger UI en:
[http://localhost:8080/q/swagger-ui](http://localhost:8080/q/swagger-ui)

## Pruebas

Para ejecutar la batería de pruebas (unitarias y de integración REST):

```bash
./mvnw clean test
```

## Seguridad (Inyección SQL y CORS)

- **Inyección SQL:** Al ser un mock no hay persistencia directa en Base de Datos. Como mecanismo de prevención, los parámetros de ruta (`cedula`) son obligados a ser puramente numéricos mediante validación Regex (`^[0-9]+$`). Cualquier otro valor será rechazado en la capa de transporte con HTTP 400.
- **CORS:** Habilitado expresamente para facilitar la integración con React local. Se aceptan los orígenes `localhost:3000` y `localhost:5173`.
