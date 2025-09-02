# Transfer Microservice

Este microservicio gestiona las transferencias entre cuentas dentro del sistema.

## Funcionalidades principales
- Expone una API (`TransferAPI`) para realizar operaciones de transferencia.
- Configuración personalizada en `application.properties`.
- Clase principal: `TransferApplication`.

## Estructura
- `src/main/java/bo/edu/ucb/ms/transfer/TransferApplication.java`: Punto de entrada del microservicio.
- `src/main/java/bo/edu/ucb/ms/transfer/api/TransferAPI.java`: API REST para operaciones de transferencia.
- `src/main/resources/application.properties`: Configuración del microservicio.

## Pruebas
- `src/test/java/bo/edu/ucb/ms/transfer/TransferApplicationTests.java`: Pruebas unitarias y de integración.
