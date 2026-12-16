package com.espe.pedidos.controller;

import com.espe.pedidos.model.Pedido;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.test.StepVerifier;

import java.time.Duration;

@SpringBootTest
@AutoConfigureWebTestClient
class PedidoControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    // 1erPrueba: consultar todos los pedidos
    @Test
    void debeListarTodosLosPedidos() {

        webTestClient.get()
                .uri("/api/pedidos")
                .exchange()
                .expectStatus().isOk()
                .expectHeader()
                .contentTypeCompatibleWith(MediaType.APPLICATION_JSON)
                .expectBodyList(Pedido.class)
                .hasSize(6);
    }

    // 2daPrueba: consultar pedidos aprobados
    @Test
    void debeListarPedidosAprobados() {

        webTestClient.get()
                .uri("/api/pedidos/aprobados")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.length()").isEqualTo(3)
                .jsonPath("$[0].estado").isEqualTo("APROBADO")
                .jsonPath("$[1].estado").isEqualTo("APROBADO")
                .jsonPath("$[2].estado").isEqualTo("APROBADO");
    }

    // 3erPrueba: consultar un pedido existente
    @Test
    void debeEncontrarPedidoExistente() {

        webTestClient.get()
                .uri("/api/pedidos/1")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.id").isEqualTo(1)
                .jsonPath("$.cliente").isEqualTo("Maria")
                .jsonPath("$.total").isEqualTo(150.0)
                .jsonPath("$.estado").isEqualTo("APROBADO");
    }

    // 4taPrueba: consultar un pedido inexistente
    @Test
    void debeRetornar404CuandoNoExistePedido() {

        webTestClient.get()
                .uri("/api/pedidos/999")
                .exchange()
                .expectStatus().isNotFound();
    }

    // 5taPrueba: verificar el flujo de eventos SSE
    @Test
    void debeEmitirEventosSSE() {

        var resultado = webTestClient.get()
                .uri("/api/pedidos/eventos")
                .accept(MediaType.TEXT_EVENT_STREAM)
                .exchange()
                .expectStatus().isOk()
                .expectHeader()
                .contentTypeCompatibleWith(MediaType.TEXT_EVENT_STREAM)
                .returnResult(Pedido.class);

        StepVerifier.create(
                        resultado.getResponseBody()
                                .map(Pedido::getId))
                .expectNext(1L, 2L, 3L, 4L, 5L, 6L)
                .expectComplete()
                .verify(Duration.ofSeconds(15));
    }
}