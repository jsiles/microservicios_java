# Gateway Microservice

Este microservicio funciona como puerta de entrada (API Gateway) para el sistema.

## Funcionalidades principales
- Encapsula el acceso a los microservicios internos.
- Gestiona el enrutamiento de las solicitudes externas hacia los servicios correspondientes.
- Configuración personalizada en `application.properties`.
- Clase principal: `GatewayApplication`.

## Estructura
- `src/main/java/bo/edu/ucb/ms/gateway/GatewayApplication.java`: Punto de entrada del microservicio.
- `src/main/resources/application.properties`: Configuración del microservicio.

## Pruebas
- `src/test/java/bo/edu/ucb/ms/gateway/GatewayApplicationTests.java`: Pruebas unitarias y de integración.
