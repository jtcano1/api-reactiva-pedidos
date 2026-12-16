package com.espe.pedidos.service;

import com.espe.pedidos.model.Pedido;
import org.junit.jupiter.api.Test;
import reactor.test.StepVerifier;

import java.time.Duration;

class PedidoServiceReactivoTest {

    private final PedidoService servicio = new PedidoService();

    // 1erPrueba: verificar la emision de todos los pedidos
    @Test
    void debeEmitirTodosLosPedidos() {

        StepVerifier.create(servicio.listarPedidosReactivos())
                .expectNextCount(6)
                .verifyComplete();
    }

    // 2daPrueba: verificar los pedidos aprobados
    @Test
    void debeEmitirSoloPedidosAprobados() {

        StepVerifier.create(servicio.listarAprobadosReactivos())
                .expectNextMatches(pedido ->
                        pedido.getId().equals(1L)
                                && "APROBADO".equals(pedido.getEstado())
                                && pedido.getTotal() >= 100)
                .expectNextMatches(pedido ->
                        pedido.getId().equals(2L)
                                && "APROBADO".equals(pedido.getEstado())
                                && pedido.getTotal() >= 100)
                .expectNextMatches(pedido ->
                        pedido.getId().equals(3L)
                                && "APROBADO".equals(pedido.getEstado())
                                && pedido.getTotal() >= 100)
                .verifyComplete();
    }

    // 3erPrueba: buscar un pedido existente mediante Mono
    @Test
    void debeEncontrarPedidoPorId() {

        StepVerifier.create(servicio.buscarPedidoPorId(1L))
                .expectNextMatches(pedido ->
                        pedido.getId().equals(1L)
                                && "Maria".equals(pedido.getCliente())
                                && pedido.getTotal() == 150.00)
                .verifyComplete();
    }

    // 4taPrueba: buscar un pedido inexistente
    @Test
    void debeCompletarSinEmitirPedidoInexistente() {

        StepVerifier.create(servicio.buscarPedidoPorId(999L))
                .verifyComplete();
    }

    // 5taPrueba: verificar la emision progresiva de eventos
    @Test
    void debeEmitirEventosProgresivamente() {

        StepVerifier.withVirtualTime(servicio::emitirEventosPedidos)
                .expectSubscription()
                .expectNoEvent(Duration.ofMillis(999))
                .thenAwait(Duration.ofMillis(1))
                .expectNextMatches(pedido ->
                        pedido.getId().equals(1L))
                .thenAwait(Duration.ofSeconds(5))
                .expectNextCount(5)
                .verifyComplete();
    }

    // 6taPrueba: verificar el orden de emision
    @Test
    void debeMantenerOrdenDeLosPedidos() {

        StepVerifier.create(
                        servicio.listarPedidosReactivos()
                                .map(Pedido::getId))
                .expectNext(1L, 2L, 3L, 4L, 5L, 6L)
                .verifyComplete();
    }
}