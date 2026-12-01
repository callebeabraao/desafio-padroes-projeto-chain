package br.com.dio.chain;

import java.math.BigDecimal;

/**
 * Handler base da cadeia. Cada aprovador conhece apenas o limite
 * da sua alçada e quem é o próximo da fila.
 */
public abstract class Aprovador {

    private Aprovador proximo;
    private final String cargo;
    private final BigDecimal limite;

    protected Aprovador(String cargo, BigDecimal limite) {
        this.cargo = cargo;
        this.limite = limite;
    }

    /** Define o próximo da cadeia e o retorna, permitindo encadear chamadas. */
    public Aprovador definirProximo(Aprovador proximo) {
        this.proximo = proximo;
        return proximo;
    }

    public void processar(Solicitacao solicitacao) {
        if (solicitacao.valor().compareTo(limite) <= 0) {
            aprovar(solicitacao);
        } else if (proximo != null) {
            System.out.printf("  [%s] valor acima da minha alçada (R$ %s). Encaminhando...%n", cargo, limite);
            proximo.processar(solicitacao);
        } else {
            System.out.printf("  [%s] REJEITADO: valor R$ %s excede qualquer alçada.%n", cargo, solicitacao.valor());
        }
    }

    private void aprovar(Solicitacao s) {
        System.out.printf("  [%s] APROVADO: R$ %s para %s (%s)%n", cargo, s.valor(), s.solicitante(), s.motivo());
    }
}
