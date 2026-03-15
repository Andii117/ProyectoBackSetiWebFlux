package com.seti.pedido_api.model.xml;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import lombok.Data;

/**
 * Respuesta del servicio SOAP.
 */
@Data
public class EnvioPedidoAcmeResponse {

    @JacksonXmlProperty(localName = "EnvioPedidoResponse")
    private EnvioPedidoResponse envioPedidoResponse;

}
