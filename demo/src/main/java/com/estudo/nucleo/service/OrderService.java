package com.estudo.nucleo.service;

import com.estudo.nucleo.domain.Order;
import com.estudo.nucleo.domain.Product;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OrderService {
    private final InventoryDomainService inventory;
    private final Map<UUID, Order> orders = new ConcurrentHashMap<>();

    public OrderService(InventoryDomainService inventory) {
        this.inventory = inventory;
    }

    public Order createOrder(UUID skuId, int qty) {
        Product p = inventory.getById(skuId);
        BigDecimal total = p.unitPrice().multiply(BigDecimal.valueOf(qty));
        Order order = new Order(skuId, qty, total);
        orders.put(order.getId(), order);
        return order;
    }

    public Order reserveInventory(UUID orderId) {
        Order order = orders.get(orderId);
        inventory.applyBatchMovement(order.getProductId(), -order.getQty());
        order.setStatus(Order.Status.RESERVED);
        return order;
    }

    public Order confirmSettlement(UUID orderId) {
        Order order = orders.get(orderId);
        if (order.getStatus() != Order.Status.RESERVED) {
            throw new IllegalStateException("Pedido precisa estar reservado antes do fechamento.");
        }
        order.setStatus(Order.Status.SETTLED);
        return order;
    }
}