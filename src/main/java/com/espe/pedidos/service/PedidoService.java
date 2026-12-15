package com.espe.pedidos.service;

import com.espe.pedidos.model.Pedido;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    // Pedidos almacenados temporalmente en la memoria
    private final List<Pedido> pedidos = List.of(
            new Pedido(1L, "Maria", 150.00, "APROBADO"),
            new Pedido(2L, "Ana", 100.00, "APROBADO"),
            new Pedido(3L, "Maria", 250.00, "APROBADO"),
            new Pedido(4L, "Carlos", 80.00, "PENDIENTE"),
            new Pedido(5L, "Ana", 180.00, "PENDIENTE"),
            new Pedido(6L, "Luis", 50.00, "PENDIENTE")
    );
}
