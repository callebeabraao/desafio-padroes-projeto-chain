package br.com.dio.chain;

import java.math.BigDecimal;

/** Pedido de reembolso que percorre a cadeia de aprovadores. */
public record Solicitacao(String solicitante, String motivo, BigDecimal valor) {
}
