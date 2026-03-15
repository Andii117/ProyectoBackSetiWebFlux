package com.seti.pedido_api.model.xml;


import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import lombok.Data;

/**
 * Datos del envío retornados por ACME.
 */
@Data
public class EnvioPedidoResponse {

    @JacksonXmlProperty(localName = "Codigo")
    private String codigo;

    @JacksonXmlProperty(localName = "Mensaje")
    private String mensaje;

}
