package br.com.dio.chain;

import java.math.BigDecimal;

public class Gerente extends Aprovador {
    public Gerente() {
        super("Gerente", new BigDecimal("10000"));
    }
}
