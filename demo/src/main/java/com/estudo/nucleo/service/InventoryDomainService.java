package com.estudo.nucleo.service;

import com.estudo.nucleo.domain.Product;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class InventoryDomainService {
    private final Map<UUID, Product> stock = new ConcurrentHashMap<>();

    public Product registerProduct(String name, int qty, int minStock, BigDecimal price) {
        Product p = new Product(UUID.randomUUID(), name, qty, minStock, price);
        stock.put(p.id(), p);
        return p;
    }

    public int calculateReorderPoint(UUID skuId) {
        Product p = stock.get(skuId);
        // Regra simples: se estoque <= mínimo, sugerir reposição para 3x o mínimo
        return p.stockQty() <= p.minStock() ? (p.minStock() * 3) - p.stockQty() : 0;
    }

    public void applyBatchMovement(UUID skuId, int deltaQty) {
        Product current = stock.get(skuId);
        int updatedQty = current.stockQty() + deltaQty;
        if (updatedQty < 0) {
            throw new IllegalStateException("Estoque insuficiente para o produto: " + current.name());
        }
        stock.put(skuId, new Product(current.id(), current.name(), updatedQty, current.minStock(), current.unitPrice()));
    }

    public Product getById(UUID skuId) {
        return stock.get(skuId);
    }
}