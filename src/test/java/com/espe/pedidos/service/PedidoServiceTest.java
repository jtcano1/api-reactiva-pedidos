package com.espe.pedidos.service;

import com.espe.pedidos.model.Pedido;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(OutputCaptureExtension.class)
class PedidoServiceTest {

    @Test
    void debeObtenerTodosLosPedidos() {

        // Arrange
        PedidoService servicio = new PedidoService();
        // Act
        List<Pedido> resultado = servicio.obtenerPedidos();
        // Assert
        assertEquals(6, resultado.size());
    }

    @Test
    void debeFiltrarPedidosAprobados() {

        // Arrange
        PedidoService servicio = new PedidoService();

        // Act
        List<Pedido> resultado =
                servicio.obtenerPedidosAprobados();

        // Assert
        assertEquals(3, resultado.size());

        assertTrue(resultado.stream()
                .allMatch(pedido ->
                        "APROBADO".equals(pedido.getEstado())
                                && pedido.getTotal() >= 100));

        assertEquals(List.of(1L, 2L, 3L),
                resultado.stream()
                        .map(Pedido::getId)
                        .toList());
    }

    @Test
    void debeIncluirPedidoConTotalIgualACien() {

        // Arrange
        PedidoService servicio = new PedidoService();

        // Act
        List<Pedido> resultado =
                servicio.obtenerPedidosAprobados();

        // Assert
        assertTrue(resultado.stream()
                .anyMatch(pedido ->
                        pedido.getTotal() == 100.0));
    }

    @Test
    void debeExcluirPedidosPendientes() {

        // Arrange
        PedidoService servicio = new PedidoService();

        // Act
        List<Pedido> resultado =
                servicio.obtenerPedidosAprobados();

        // Assert
        assertFalse(resultado.stream()
                .anyMatch(pedido ->
                        "PENDIENTE".equals(pedido.getEstado())));
    }

    @Test
    void debeObtenerClientesUnicosYOrdenados() {

        // Arrange
        PedidoService servicio = new PedidoService();
        List<String> esperado = List.of("ANA", "MARIA");

        // Act
        List<String> resultado =
                servicio.obtenerClientesAprobados();

        // Assert
        assertEquals(esperado, resultado);
    }

    @Test
    void debeMostrarResumenDePedidos(CapturedOutput salida) {

        // Arrange
        PedidoService servicio = new PedidoService();

        // Act
        servicio.mostrarResumenPedidos();

        // Assert
        assertTrue(salida.getOut().contains("Pedido: 1 |"));
        assertTrue(salida.getOut().contains("Pedido: 2 |"));
        assertTrue(salida.getOut().contains("Pedido: 3 |"));

        assertFalse(salida.getOut().contains("Pedido: 5 |"));

        assertTrue(salida.getOut().contains(
                "Procesamiento de pedidos completado."));
    }
}
