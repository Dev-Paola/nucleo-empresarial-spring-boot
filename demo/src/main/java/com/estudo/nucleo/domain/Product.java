package com.estudo.nucleo.domain;

import java.math.BigDecimal;
import java.util.UUID;

public record Product(UUID id, String name, int stockQty, int minStock, BigDecimal unitPrice) {}