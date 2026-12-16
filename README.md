
# API Reactiva de Pedidos

## Descripción del proyecto

API REST reactiva desarrollada en Java para la consulta y el procesamiento de pedidos, aplicando conceptos de programación funcional, programación reactiva y pruebas automatizadas.

El sistema permite consultar pedidos, filtrar pedidos aprobados, buscar pedidos por su identificador y emitir eventos de manera progresiva mediante Server-Sent Events (SSE).

Los datos se almacenan en memoria, por lo que no se requiere una base de datos externa.

## Tecnologías utilizadas

- Java 21
- Spring Boot 3.5.16
- Spring WebFlux
- Project Reactor
- Maven
- JUnit 5
- StepVerifier
- WebTestClient
- IntelliJ IDEA
- Postman
- Git y GitHub

## Programación funcional

Se implementaron las siguientes interfaces funcionales:

- Predicate: validación de pedidos aprobados con un total mayor o igual a 100.
- Function: transformación de nombres de clientes a mayúsculas.
- Consumer: presentación del resumen de pedidos mediante registros en consola.
- Supplier: generación de un mensaje de finalización del procesamiento.

También se utilizó Streams API mediante las operaciones filter, map, distinct, sorted y forEach.

## Programación reactiva

Se utilizaron los componentes de Project Reactor:

- Mono: consulta individual de pedidos.
- Flux: consulta y filtrado de múltiples pedidos.
- SSE: emisión progresiva de pedidos con intervalos de un segundo.

## Endpoints de la API

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | /api/pedidos | Listar todos los pedidos |
| GET | /api/pedidos/aprobados | Listar pedidos aprobados con total mayor o igual a 100 |
| GET | /api/pedidos/{id} | Buscar un pedido por su identificador |
| GET | /api/pedidos/eventos | Emitir pedidos mediante eventos SSE |

## Estructura del proyecto

- model: modelo de datos Pedido.
- service: lógica funcional y reactiva.
- controller: exposición de los endpoints REST.
- test: pruebas unitarias, reactivas y de integración.

## Requisitos de ejecución

- JDK 21.
- Conexión a Internet para la descarga inicial de dependencias.
- Puerto 8080 disponible.

## Instalación y ejecución

Clonar el repositorio:

```bash
git clone https://github.com/jtcano1/api-reactiva-pedidos.git
cd api-reactiva-pedidos
```

Ejecutar la aplicación en Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

La aplicación estará disponible en:

http://localhost:8080/api/pedidos

## Pruebas automatizadas

Para ejecutar todas las pruebas en Windows:

```powershell
.\mvnw.cmd clean test
```

Resultados obtenidos:

| Tipo de prueba | Cantidad |
|----------------|----------|
| Pruebas unitarias con JUnit 5 | 6 |
| Pruebas reactivas con StepVerifier | 6 |
| Pruebas de integración con WebTestClient | 5 |
| Prueba de carga del contexto de Spring | 1 |
| Total | 18 |

Las 18 pruebas se ejecutaron correctamente, sin fallos, errores ni pruebas omitidas.

## Pruebas manuales

Se realizaron pruebas mediante Postman para verificar las respuestas HTTP, la consulta de pedidos, el filtrado de datos, el manejo de pedidos inexistentes y la emisión progresiva de eventos SSE.

## Pruebas con Postman

En la carpeta `postman` se incluye la colección de solicitudes HTTP utilizada para verificar el funcionamiento de la API.

### Pasos para ejecutar las solicitudes

1. Iniciar la aplicación Spring Boot.
2. Abrir Postman y seleccionar la opción Import.
3. Importar el archivo `postman/API_Pedidos.postman_collection.json`.
4. Ejecutar las solicitudes disponibles en la colección.

La colección contiene las siguientes solicitudes:

| Solicitud | Endpoint |
|---|---|
| Listar todos los pedidos | GET /api/pedidos |
| Listar pedidos aprobados | GET /api/pedidos/aprobados |
| Buscar pedido existente | GET /api/pedidos/1 |
| Buscar pedido inexistente | GET /api/pedidos/999 |
| Emisión reactiva de eventos SSE | GET /api/pedidos/eventos |

Las solicitudes están configuradas para utilizar la dirección `http://localhost:8080`.