package com.seti.pedido_api.model;


import lombok.Data;

/**
 * Datos del pedido enviados por la tienda.
 */
@Data
public class EnviarPedido {

    private String numPedido;
    private String cantidadPedido;
    private String codigoEAN;
    private String nombreProducto;
    private String numDocumento;
    private String direccion;

}
