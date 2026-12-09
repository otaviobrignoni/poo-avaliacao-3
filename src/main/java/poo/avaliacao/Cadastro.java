package poo.avaliacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import poo.avaliacao.entity.Passageiro;
import poo.avaliacao.entity.SistemaVendas;
import poo.avaliacao.entity.Voo;

import static poo.avaliacao.Util.*;

final class Cadastro {
    static String cadastrarVoo() {
        clear();
        IO.println("Digite /voltar para retornar ao menu.");
        String codigo = lerStringValida("Digite o código do voo: ");
        String origem = lerStringValida("Digite a origem do voo: ");
        String destino = lerStringValida("Digite o destino do voo: ");
        LocalDateTime partida = lerPartida();
        int capacidade = lerInteiroPositivo("Digite a capacidade do avião: ");
        BigDecimal tarifa = lerDecimalValido("Digite a tarifa do voo: ");
        try {
            Voo voo = SistemaVendas.cadastrarVoo(codigo, origem, destino, partida, capacidade, tarifa);
            return "Voo cadastrado. Código: " + voo.getCodigo() + ", Partida: " + voo.getPartidaFormatada();
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        }
    }

    static String cadastrarPassageiro() {
        clear();
        IO.println("Digite /voltar para retornar ao menu.");
        String nome = lerStringValida("Digite o nome do passageiro: ");
        Passageiro passageiro = SistemaVendas.cadastrarPassageiro(nome);
        return "Passageiro cadastrado. Código: " + passageiro.getCodigo();
    }

    private static LocalDateTime lerPartida() {
        while (true) {
            try {
                return Voo.lerPartida(lerStringValida("Digite a data e hora da partida (dd/MM/yyyy HH:mm): "));
            } catch (IllegalArgumentException e) {
                desenharLinha(e.getMessage());
            }
        }
    }
}
