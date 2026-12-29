package com.estudo.nucleo.domain;

import java.math.BigDecimal;
import java.util.UUID;

public class Order {
    public enum Status { CREATED, RESERVED, SETTLED }

    private final UUID id = UUID.randomUUID();
    private final UUID productId;
    private final int qty;
    private final BigDecimal total;
    private Status status = Status.CREATED;

    public Order(UUID productId, int qty, BigDecimal total) {
        this.productId = productId;
        this.qty = qty;
        this.total = total;
    }

    public UUID getId() { return id; }
    public UUID getProductId() { return productId; }
    public int getQty() { return qty; }
    public BigDecimal getTotal() { return total; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
}