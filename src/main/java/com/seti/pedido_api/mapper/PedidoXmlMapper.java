package com.seti.pedido_api.mapper;


import com.seti.pedido_api.model.EnviarPedido;

/**
 * Mapper encargado de transformar la información de un pedido desde JSON hacia
 * un request SOAP en formato XML.
 *
 * <p>
 * Este mapper toma un objeto {@link EnviarPedido} y genera un XML conforme
 * al esquema SOAP esperado por el servicio externo de ACME.
 * </p>
 *
 * <p>
 * No realiza validaciones de los datos, asume que el objeto {@link EnviarPedido}
 * contiene todos los campos obligatorios.
 * </p>
 *
 * <p>
 * <b>Ejemplo de uso:</b>
 * <pre>{@code
 * EnviarPedido pedido = new EnviarPedido(...);
 * String xml = PedidoXmlMapper.buildSoapRequest(pedido);
 * }</pre>
 * </p>
 *
 * <b>Autor:</b> Harold Andres Jara <br>
 * <b>Versión:</b> 1.0 <br>
 * <b>Fecha:</b> 2026-03-15
 */
public class PedidoXmlMapper {

    /**
     * Construye un XML SOAP a partir de la información de un pedido.
     *
     * <p>
     * Genera un XML con la estructura SOAP esperada por el servicio externo,
     * usando los campos del objeto {@link EnviarPedido}:
     * </p>
     * <ul>
     *   <li>pedido → numPedido</li>
     *   <li>Cantidad → cantidadPedido</li>
     *   <li>EAN → codigoEAN</li>
     *   <li>Producto → nombreProducto</li>
     *   <li>Cedula → numDocumento</li>
     *   <li>Direccion → direccion</li>
     * </ul>
     *
     * @param enviarPedido Objeto {@link EnviarPedido} con los datos del pedido.
     * @return {@link String} que representa el XML SOAP completo listo para enviarse
     *         al servicio externo.
     */
    public static String buildSoapRequest(EnviarPedido enviarPedido) {

        return """
        <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
        xmlns:env="http://WSDLs/EnvioPedidos/EnvioPedidosAcme">
        <soapenv:Header/>
        <soapenv:Body>
        <env:EnvioPedidoAcme>
        <EnvioPedidoRequest>
        <pedido>%s</pedido>
        <Cantidad>%s</Cantidad>
        <EAN>%s</EAN>
        <Producto>%s</Producto>
        <Cedula>%s</Cedula>
        <Direccion>%s</Direccion>
        </EnvioPedidoRequest>
        </env:EnvioPedidoAcme>
        </soapenv:Body>
        </soapenv:Envelope>
        """.formatted(
                enviarPedido.getNumPedido(),
                enviarPedido.getCantidadPedido(),
                enviarPedido.getCodigoEAN(),
                enviarPedido.getNombreProducto(),
                enviarPedido.getNumDocumento(),
                enviarPedido.getDireccion()
        );
    }
}
