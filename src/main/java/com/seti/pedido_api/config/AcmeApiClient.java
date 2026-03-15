package com.seti.pedido_api.config;


import com.seti.pedido_api.model.EnviarPedidoRespuesta;
import com.seti.pedido_api.model.PedidoResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

/**
 * Cliente encargado de consumir el API externo de ACME.
 */
@Component
public class AcmeApiClient {

    private final WebClient webClient;

    public AcmeApiClient(WebClient webClient) {
        this.webClient = webClient;
    }

    public Mono<String> enviarPedido(String xmlRequest) {

        return webClient.post()
                .uri("https://run.mocky.io/v3/19217075-6d4e-4818-98bc-416d1feb7b84")
                .bodyValue(xmlRequest)
                .retrieve()
                .bodyToMono(String.class);

    }

}
