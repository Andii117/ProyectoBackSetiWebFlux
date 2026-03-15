package com.seti.pedido_api.model.xml;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import lombok.Data;

/**
 * Body SOAP de respuesta.
 */
@Data
public class SoapBodyResponse {

    @JacksonXmlProperty(localName = "EnvioPedidoAcmeResponse")
    private EnvioPedidoAcmeResponse envioPedidoAcmeResponse;

}
