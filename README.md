# Núcleo Empresarial — Java & Spring Boot

Desenvolvi este projeto em **Java 21 com Spring Boot** para estudar e praticar, na prática, a modelagem de regras de negócio do **Núcleo Empresarial**, sem depender de front-end ou de um banco de dados externo nesta etapa inicial.

A minha ideia foi ir além de um CRUD simples e isolar o fluxo real de operações em serviços separados, usando `CommandLineRunner` para executar toda a simulação direto no console assim que a aplicação sobe.

## O que eu implementei

* **Gestão de Estoque (`InventoryDomainService`):** cadastro de produtos, movimentação de lotes com proteção contra estoque negativo e cálculo automático do ponto de reposição quando o estoque atinge o nível mínimo.
* **Ciclo de Pedidos (`OrderService`):** criação de pedidos, reserva de estoque e fechamento seguindo as transições de estado (`CREATED` → `RESERVED` → `SETTLED`), impedindo que etapas sejam puladas.
* **Faturamento e Conciliação (`InvoiceService`):** emissão de nota fiscal simulada e validação do pagamento em relação ao valor total do pedido.
* **Execução no Console (`NucleoApplication`):** simulação completa do fluxo do início ao fim exibindo cada mudança de estado no terminal.

## Tecnologias utilizadas

* Java 21
* Spring Boot (v4.2.1)
* Maven Wrapper (`mvnw` / `mvnw.cmd`)
* H2 Database (configurado no projeto, com dados mantidos em memória via `ConcurrentHashMap` nesta fase)

## Estrutura do projeto

```text
demo/
└── src/main/java/com/estudo/nucleo/
    ├── NucleoApplication.java          # Classe principal com CommandLineRunner
    ├── domain/                         # Modelos de domínio (Product, Order, Invoice)
    └── service/                        # Regras de negócio (Inventory, Order, Invoice)
