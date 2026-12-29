package com.estudo.nucleo;

import com.estudo.nucleo.domain.Order;
import com.estudo.nucleo.domain.Product;
import com.estudo.nucleo.service.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.math.BigDecimal;

@SpringBootApplication
public class NucleoApplication {
    public static void main(String[] args) {
        SpringApplication.run(NucleoApplication.class, args);
    }

    @Bean
    CommandLineRunner run(InventoryDomainService inventory, OrderService orders, InvoiceService invoices) {
        return args -> {
            Product cafe = inventory.registerProduct("Café Especial 500g", 10, 5, new BigDecimal("42.50"));
            System.out.println("Produto cadastrado: " + cafe.name() + " | Estoque: " + cafe.stockQty());

            Order order = orders.createOrder(cafe.id(), 6);
            System.out.println("Pedido criado: " + order.getStatus() + " | Total: R$ " + order.getTotal());

            orders.reserveInventory(order.getId());
            System.out.println("Após reserva -> Status: " + order.getStatus()
                    + " | Estoque restante: " + inventory.getById(cafe.id()).stockQty());

            orders.confirmSettlement(order.getId());
            System.out.println("Após fechamento -> Status: " + order.getStatus());

            String nf = invoices.issueInvoice(order);
            boolean pago = invoices.reconcilePayment(order, new BigDecimal("255.00"));
            System.out.println("Nota emitida: " + nf + " | Pagamento conciliado? " + pago);

            int reposicao = inventory.calculateReorderPoint(cafe.id());
            System.out.println("Sugestão de reposição automática: " + reposicao + " unidades");
        };
    }
}