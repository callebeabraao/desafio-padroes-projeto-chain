package br.com.dio.chain;

import java.math.BigDecimal;

public class Diretor extends Aprovador {
    public Diretor() {
        super("Diretor", new BigDecimal("50000"));
    }
}
