package com.seti.pedido_api.model;

import lombok.Data;

/**
 * Resultado del sistema de envíos.
 */
@Data
public class EnviarPedidoRespuesta {

    private String codigoEnvio;
    private String estado;

}
