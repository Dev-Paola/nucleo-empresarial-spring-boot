package com.estudo.nucleo.service;

import com.estudo.nucleo.domain.Order;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class InvoiceService {
    public String issueInvoice(Order order) {
        return "NF-e #" + UUID.randomUUID().toString().substring(0, 8).toUpperCase()
                + " | Pedido: " + order.getId()
                + " | Valor: R$ " + order.getTotal();
    }

    public boolean reconcilePayment(Order order, java.math.BigDecimal paidAmount) {
        return order.getTotal().compareTo(paidAmount) == 0;
    }
}