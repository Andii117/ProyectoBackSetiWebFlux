package com.seti.pedido_api.model;


import lombok.Data;

/**
 * Request REST recibido para enviar un pedido.
 */
@Data
public class PedidoRequest {

    private EnviarPedido enviarPedido;

}
