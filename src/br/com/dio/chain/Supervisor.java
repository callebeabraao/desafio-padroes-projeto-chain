package br.com.dio.chain;

import java.math.BigDecimal;

public class Supervisor extends Aprovador {
    public Supervisor() {
        super("Supervisor", new BigDecimal("1000"));
    }
}
