package com.seti.pedido_api.model.xml;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import lombok.Data;

/**
 * Envelope SOAP de respuesta.
 */
@Data
public class SoapEnvelopeResponse {

    @JacksonXmlProperty(localName = "Body")
    private SoapBodyResponse body;

}