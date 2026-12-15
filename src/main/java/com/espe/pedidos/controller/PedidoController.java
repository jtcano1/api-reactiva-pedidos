package com.espe.pedidos.controller;

import com.espe.pedidos.model.Pedido;
import com.espe.pedidos.service.PedidoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    // Inyeccion de dependencias por constructor
    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    // Consultar todos los pedidos
    @GetMapping
    public Flux<Pedido> listarPedidos() {
        return pedidoService.listarPedidosReactivos();
    }

    // Consultar pedidos aprobados con total >= 100
    @GetMapping("/aprobados")
    public Flux<Pedido> listarAprobados() {
        return pedidoService.listarAprobadosReactivos();
    }

    // Consultar un pedido por ID
    @GetMapping("/{id}")
    public Mono<Pedido> buscarPorId(@PathVariable Long id) {
        return pedidoService.buscarPedidoPorId(id)
                .switchIfEmpty(Mono.error(
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Pedido no encontrado"
                        )
                ));
    }

    // Emitir eventos progresivamente mediante SSE
    @GetMapping(value = "/eventos",
            produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<Pedido> emitirEventos() {
        return pedidoService.emitirEventosPedidos();
    }
}
