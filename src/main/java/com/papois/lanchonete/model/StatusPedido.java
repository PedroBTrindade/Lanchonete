package com.papois.lanchonete.model;

/**
 * Enum que representa o ciclo de vida de um Pedido.
 * ABERTO     -> pedido em montagem/registrado, ainda não pago.
 * PAGO       -> pagamento confirmado e comprovante emitido (RF03).
 * CANCELADO  -> pedido cancelado (ex.: erro de lançamento).
 */
public enum StatusPedido {
    ABERTO,
    PAGO,
    CANCELADO
}
