package com.seti.pedido_api.service;


import ch.qos.logback.core.net.SyslogOutputStream;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.seti.pedido_api.config.AcmeApiClient;
import com.seti.pedido_api.mapper.PedidoXmlMapper;
import com.seti.pedido_api.model.EnviarPedidoRespuesta;
import com.seti.pedido_api.model.PedidoRequest;
import com.seti.pedido_api.model.PedidoResponse;
import com.seti.pedido_api.model.xml.EnvioPedidoResponse;
import com.seti.pedido_api.model.xml.SoapEnvelopeResponse;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;


/**
 * Servicio encargado de procesar el envío de pedidos a la API externa de ACME.
 *
 * <p>
 * Este servicio realiza las siguientes tareas:
 * </p>
 * <ul>
 *   <li>Transforma un objeto {@link PedidoRequest} (JSON) a XML SOAP usando {@link PedidoXmlMapper}.</li>
 *   <li>Envía la petición SOAP a través del {@link AcmeApiClient}.</li>
 *   <li>Transforma la respuesta XML a {@link PedidoResponse} (JSON).</li>
 *   <li>En caso de error con el servicio externo, devuelve una respuesta MOCK predeterminada.</li>
 * </ul>
 *
 * <p>
 * El servicio es asíncrono y utiliza {@link Mono} de Spring WebFlux para el manejo reactivo.
 * </p>
 *
 * <b>Autor:</b> Harold Andres Jara <br>
 * <b>Versión:</b> 1.0 <br>
 * <b>Fecha:</b> 2026-03-15
 */
@Service
public class PedidoService {

    private final AcmeApiClient client;

    public PedidoService(AcmeApiClient client) {
        this.client = client;
    }

    /**
     * Procesa el pedido recibido, convirtiéndolo a XML, enviándolo al servicio externo
     * y retornando la respuesta transformada a JSON.
     *
     * <p>Si ocurre un error durante la comunicación con el servicio externo, se retorna
     * un {@link Mono} con una respuesta MOCK predeterminada.</p>
     *
     * @param request Pedido recibido desde el cliente REST.
     * @return {@link Mono} que emite la respuesta {@link PedidoResponse}.
     */
    public Mono<PedidoResponse> procesarPedido(PedidoRequest request) {

        try {
            String xml = PedidoXmlMapper.buildSoapRequest(request.getEnviarPedido());
            System.out.println("Realizando peticion al API externo");
            return client.enviarPedido(xml)
                    .map(this::mapResponse);
        } catch (Exception e) {
            System.out.print("Error al enviar el pedido a Api externo, se procede a devolver espuesta MOCK");
            return mapResponseMock(e);
        }
    }

    /**
     * Mapea la respuesta XML del servicio externo a {@link PedidoResponse}.
     *
     * @param xml XML recibido del servicio externo.
     * @return Objeto {@link PedidoResponse} con la información transformada.
     */
    private PedidoResponse mapResponse(String xml) {

        try {
            return getPedidoResponse(xml);
        } catch (Exception e) {
            return mapResponseMock(e).block();
        }
    }

    /**
     * Convierte el XML SOAP en {@link PedidoResponse}.
     *
     * @param xml XML SOAP de respuesta.
     * @return {@link PedidoResponse} con los campos {@link EnviarPedidoRespuesta} llenos.
     * @throws JsonProcessingException Si ocurre un error durante la lectura del XML.
     */
    private PedidoResponse getPedidoResponse(String xml) throws JsonProcessingException {
        XmlMapper mapper = new XmlMapper();

        SoapEnvelopeResponse envelope =
                mapper.readValue(xml, SoapEnvelopeResponse.class);

        EnvioPedidoResponse xmlResponse =
                envelope.getBody()
                        .getEnvioPedidoAcmeResponse()
                        .getEnvioPedidoResponse();

        EnviarPedidoRespuesta respuesta = new EnviarPedidoRespuesta();
        respuesta.setCodigoEnvio(xmlResponse.getCodigo());
        respuesta.setEstado(xmlResponse.getMensaje());

        PedidoResponse response = new PedidoResponse();
        response.setEnviarPedidoRespuesta(respuesta);

        return response;
    }

    /**
     * Genera una respuesta MOCK en caso de fallo del servicio externo.
     *
     * @param e Excepción que provocó la respuesta MOCK.
     * @return {@link Mono} que emite {@link PedidoResponse} con datos de prueba.
     */
    private Mono<PedidoResponse> mapResponseMock(Exception e) {

        EnviarPedidoRespuesta respuesta = new EnviarPedidoRespuesta();
        respuesta.setCodigoEnvio("80375472");
        respuesta.setEstado("Entregado exitosamente al cliente respuesta MOCK");

        PedidoResponse response = new PedidoResponse();
        response.setEnviarPedidoRespuesta(respuesta);

        return Mono.just(response);
    }

}
