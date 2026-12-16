package com.espe.pedidos.service;

import com.espe.pedidos.model.Pedido;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.time.Duration;

@Service
public class PedidoService {

    // Logger para mostrar informacion en consola
    private static final Logger LOGGER =
            LoggerFactory.getLogger(PedidoService.class);

    // Constantes para los estados de los pedidos
    private static final String APROBADO = "APROBADO";
    private static final String PENDIENTE = "PENDIENTE";

    // Datos almacenados en memoria
    private final List<Pedido> pedidos = List.of(
            new Pedido(1L, "Maria", 150.00, APROBADO),
            new Pedido(2L, "Ana", 100.00, APROBADO),
            new Pedido(3L, "Maria", 250.00, APROBADO),
            new Pedido(4L, "Carlos", 80.00, PENDIENTE),
            new Pedido(5L, "Ana", 180.00, PENDIENTE),
            new Pedido(6L, "Luis", 50.00, PENDIENTE)
    );


    // Predicate: validar estado y total del pedido
    private static final Predicate<Pedido> pedidoValido =
            pedido -> APROBADO.equals(pedido.getEstado())
                    && pedido.getTotal() >= 100;

    // transformar el nombre a mayusculas
    private static final Function<Pedido, String> obtenerCliente =
            pedido -> pedido.getCliente().toUpperCase(Locale.ROOT);

    // mostrar un resumen en la consola
    private static final Consumer<Pedido> mostrarPedido =
            pedido -> LOGGER.info(
                    "Pedido: {} | Cliente: {} | Total: ${} | Estado: {}",
                    pedido.getId(),
                    pedido.getCliente(),
                    pedido.getTotal(),
                    pedido.getEstado()
            );

    //proporcionar un mensaje de estado
    private static final Supplier<String> mensajeEstado =
            () -> "Procesamiento de pedidos completado.";

    // STREAMS API
    // Obtener todos los pedidos
    public List<Pedido> obtenerPedidos() {
        return pedidos;
    }

    // Filtrar pedidos aprobados con total mayor o igual a 100
    public List<Pedido> obtenerPedidosAprobados() {
        return pedidos.stream()
                .filter(pedidoValido)
                .toList();
    }

    // Obtener clientes sin duplicados y ordenados
    public List<String> obtenerClientesAprobados() {
        return pedidos.stream()
                .filter(pedidoValido)
                .map(obtenerCliente)
                .distinct()
                .sorted()
                .toList();
    }

    // Mostrar resumen de pedidos aprobados
    public void mostrarResumenPedidos() {
        obtenerPedidosAprobados().forEach(mostrarPedido);
        LOGGER.info("{}", mensajeEstado.get());
    }

    // PROGRAMACION REACTIVA
    // Flux: consultar todos los pedidos
    public Flux<Pedido> listarPedidosReactivos() {
        return Flux.fromIterable(pedidos);
    }

    // Flux: filtrar pedidos aprobados con total >= 100
    public Flux<Pedido> listarAprobadosReactivos() {
        return Flux.fromIterable(pedidos)
                .filter(pedidoValido);
    }

    // Mono: consultar un pedido por su identificador
    public Mono<Pedido> buscarPedidoPorId(Long id) {
        return Flux.fromIterable(pedidos)
                .filter(pedido -> pedido.getId().equals(id))
                .next();
    }

    // SSE: emitir pedidos progresivamente
    public Flux<Pedido> emitirEventosPedidos() {
        return Flux.fromIterable(pedidos)
                .delayElements(Duration.ofSeconds(1));
    }

}
