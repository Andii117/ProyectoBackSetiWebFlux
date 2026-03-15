package com.seti.pedido_api.controller;

import com.seti.pedido_api.model.PedidoRequest;
import com.seti.pedido_api.model.PedidoResponse;
import com.seti.pedido_api.service.PedidoService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

/**
 * Controlador REST para la gestión de pedidos en la API de ACME.
 *
 * <p>
 * Expone endpoints REST que permiten recibir información de pedidos en formato JSON,
 * transformarla a XML para enviar al servicio externo, y devolver la respuesta del servicio
 * en formato JSON.
 * </p>
 *
 * <p>
 * Todos los endpoints devuelven {@link Mono} de {@link PedidoResponse} para mantener
 * un comportamiento reactivo con Spring WebFlux.
 * </p>
 *
 * <p>
 * Endpoint principal:
 * <ul>
 *   <li>POST /pedido → Envia un pedido al servicio externo y devuelve la respuesta.</li>
 * </ul>
 * </p>
 *
 * <p>
 * <b>Autor:</b> Harold Andres Jara <br>
 * <b>Versión:</b> 1.0 <br>
 * <b>Fecha:</b> 2026-03-15
 * </p>
 */
@RestController
@RequestMapping("/pedido")
public class PedidoController {

    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    /**
     * Endpoint para enviar un pedido al servicio externo.
     *
     * <p>
     * Recibe un {@link PedidoRequest} en formato JSON con los datos del pedido,
     * llama al {@link PedidoService} para procesarlo, y devuelve un {@link Mono} de
     * {@link PedidoResponse} con la respuesta del servicio en formato JSON.
     * </p>
     *
     * @param request Objeto {@link PedidoRequest} que contiene la información del pedido:
     *                <ul>
     *                  <li>numPedido: número de pedido</li>
     *                  <li>cantidadPedido: cantidad de unidades</li>
     *                  <li>codigoEAN: código EAN del producto</li>
     *                  <li>nombreProducto: nombre del producto</li>
     *                  <li>numDocumento: cédula del cliente</li>
     *                  <li>direccion: dirección de envío</li>
     *                </ul>
     *
     * @return {@link Mono} de {@link PedidoResponse} que contiene la información del envío:
     *         <ul>
     *           <li>codigoEnvio: código de confirmación del servicio externo</li>
     *           <li>estado: mensaje de estado del envío</li>
     *         </ul>
     */
    @PostMapping
    public Mono<PedidoResponse> enviarPedido(@RequestBody PedidoRequest request) {

        return service.procesarPedido(request);
    }
}
