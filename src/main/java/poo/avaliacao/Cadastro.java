package poo.avaliacao;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.util.Locale;

import poo.avaliacao.entity.*;

import static poo.avaliacao.Util.*;

final class Cadastro {
    static String cadastrarVoo() {
        msgVoltar();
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
        msgVoltar();
        String nome = lerStringValida("Digite o nome do passageiro: ");
        Passageiro passageiro = SistemaVendas.cadastrarPassageiro(nome);
        return "Passageiro cadastrado. Código: " + passageiro.getCodigo();
    }

    static String registrarVenda() {
        msgVoltar();
        if (SistemaVendas.getVoos().isEmpty() || SistemaVendas.getPassageiros().isEmpty()) {
            return "Cadastre pelo menos um voo e um passageiro antes de registrar uma venda.";
        }

        try {
            desenharLinha("Voos cadastrados");
            for (Voo voo : SistemaVendas.getVoos()) {
                IO.println(voo.getCodigo() + " - " + voo.getOrigem() + " → " + voo.getDestino());
            }
            Voo voo = SistemaVendas.buscarVoo(lerStringValida("Digite o código do voo: "));

            desenharLinha("Passageiros cadastrados");
            for (Passageiro passageiro : SistemaVendas.getPassageiros()) {
                IO.println(passageiro.getCodigo() + " - " + passageiro.getNome());
            }
            Passageiro passageiro = SistemaVendas.buscarPassageiro(lerStringValida("Digite o código do passageiro: "));

            String valor = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR")).format(voo.getTarifa());
            IO.println("Valor da passagem: " + valor);
            while (true) {
                String resposta = lerStringValida("Confirmar venda? (s/n): ");
                if (resposta.equalsIgnoreCase("n")) {
                    return "Venda não confirmada.";
                }
                if (resposta.equalsIgnoreCase("s")) {
                    Venda venda = SistemaVendas.cadastrarVenda(voo, passageiro);
                    return "Venda confirmada. Código: " + venda.getCodigo() + ", Valor: " + valor;
                }
                IO.println("Digite s ou n.");
            }
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        }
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

    private static void msgVoltar() {
        clear();
        IO.println("Digite /voltar para retornar ao menu.");
    }
}
