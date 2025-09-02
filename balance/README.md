# Balance Microservice

Este microservicio gestiona el balance de cuentas dentro del sistema.

## Funcionalidades principales
- Expone una API (`BalanceAPI`) para consultar y modificar el balance de cuentas.
- Incluye un servicio (`TransferService`) para manejar transferencias entre cuentas.
- Configuración personalizada en `application.properties`.
- Clase principal: `BalanceApplication`.

## Estructura
- `src/main/java/bo/edu/ucb/ms/balance/BalanceApplication.java`: Punto de entrada del microservicio.
- `src/main/java/bo/edu/ucb/ms/balance/api/BalanceAPI.java`: API REST para operaciones de balance.
- `src/main/java/bo/edu/ucb/ms/balance/service/TransferService.java`: Lógica de transferencias.
- `src/main/resources/application.properties`: Configuración del microservicio.

## Pruebas
- `src/test/java/bo/edu/ucb/ms/balance/BalanceApplicationTests.java`: Pruebas unitarias y de integración.
