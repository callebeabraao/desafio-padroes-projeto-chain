package br.com.dio.chain;

import java.math.BigDecimal;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Montagem da cadeia: Atendente -> Supervisor -> Gerente -> Diretor
        Aprovador atendente = new Atendente();
        atendente.definirProximo(new Supervisor())
                 .definirProximo(new Gerente())
                 .definirProximo(new Diretor());

        List<Solicitacao> solicitacoes = List.of(
                new Solicitacao("Ana", "Táxi para cliente", new BigDecimal("80")),
                new Solicitacao("Bruno", "Hospedagem em viagem", new BigDecimal("750")),
                new Solicitacao("Carla", "Curso de certificação", new BigDecimal("4500")),
                new Solicitacao("Diego", "Equipamento de laboratório", new BigDecimal("30000")),
                new Solicitacao("Elisa", "Evento corporativo", new BigDecimal("120000"))
        );

        for (Solicitacao s : solicitacoes) {
            System.out.printf("%nSolicitação de %s: R$ %s%n", s.solicitante(), s.valor());
            atendente.processar(s);
        }
    }
}
