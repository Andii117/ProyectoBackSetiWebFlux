# Pedido API - ACME

API REST desarrollada en **Spring WebFlux** para el envío de pedidos a un servicio externo SOAP, transformando peticiones JSON a XML y respuestas XML a JSON. El proyecto incluye configuración para ejecutar en **Docker**.

---

## Tecnologías

- Java 17
- Spring Boot 3
- Spring WebFlux
- Reactor (Mono / Flux)
- Jackson XML
- Maven
- Docker

---

## Funcionalidades

1. **Exposición de API REST**
    - Endpoint: `POST /pedido`
    - Formato de entrada: JSON
    - Formato de salida: JSON

2. **Transformación de mensajes**
    - De JSON REST a XML SOAP para el servicio externo.
    - De XML SOAP a JSON REST como respuesta al cliente.

3. **Manejo de errores**
    - Si el servicio externo falla, devuelve un **mock** con datos predefinidos.
    - Manejo de certificados SSL de desarrollo (solo para pruebas).

---

## Ejemplo de petición

**JSON Request**
```json
{
  "enviarPedido": {
    "numPedido": "75630275",
    "cantidadPedido": "1",
    "codigoEAN": "00110000765191002104587",
    "nombreProducto": "Armario INVAL",
    "numDocumento": "1113987400",
    "direccion": "CR 72B 45 12 APT 301"
  }
}
```

## XML SOAP generado

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:env="http://WSDLs/EnvioPedidos/EnvioPedidosAcme">
   <soapenv:Header/>
   <soapenv:Body>
      <env:EnvioPedidoAcme>
         <EnvioPedidoRequest>
            <pedido>75630275</pedido>
            <Cantidad>1</Cantidad>
            <EAN>00110000765191002104587</EAN>
            <Producto>Armario INVAL</Producto>
            <Cedula>1113987400</Cedula>
            <Direccion>CR 72B 45 12 APT 301</Direccion>
         </EnvioPedidoRequest>
      </env:EnvioPedidoAcme>
   </soapenv:Body>
</soapenv:Envelope>
```
## JSON Response
```json
{
  "enviarPedidoRespuesta": {
    "codigoEnvio": "80375472",
    "estado": "Entregado exitosamente al cliente"
  }
}
```

## Estructura del proyecto
```
pedido-api/
├─ src/main/java/com/seti/pedido_api
│  ├─ client/          -> Configuración del WebClient (SSL deshabilitado)
│  ├─ controller/      -> Controlador REST
│  ├─ mapper/          -> Mapper de JSON a XML
│  ├─ model/           -> Modelos de Request/Response
│  ├─ service/         -> Lógica de negocio y transformación
├─ src/main/resources
│  └─ application.yml  -> Configuración de la aplicación
├─ pom.xml             -> Dependencias Maven
└─ Dockerfile          -> Configuración para Docker
```

## Configuración de Docker

1. * Build de la imagen
```
 docker build -t pedido-api .
```

2. * Ejecutar el contenedor
```
 docker run -p 8080:8080 pedido-api
```
 ## Probar la API
```
 curl -X POST http://localhost:8080/pedido \
  -H "Content-Type: application/json" \
  -d '{"enviarPedido":{"numPedido":"75630275","cantidadPedido":"1","codigoEAN":"00110000765191002104587","nombreProducto":"Armario INVAL","numDocumento":"1113987400","direccion":"CR 72B 45 12 APT 301"}}'
```

# Notas importantes

 * La configuración de SSL deshabilitada solo es para desarrollo, no usar en producción.

 * El proyecto está documentado con Javadoc para cada clase y método.

 * Las respuestas y peticiones están limitadas a 20 líneas por método para cumplir con buenas prácticas de mantenibilidad.

# Autor
 * Harold Andres Jara Granados
 * 3182673318
 * andresjara640@gmail.com
 * Ingeniero de sistemas