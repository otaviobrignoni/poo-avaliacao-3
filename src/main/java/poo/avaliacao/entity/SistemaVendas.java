package poo.avaliacao.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.random.RandomGenerator;

public final class SistemaVendas {
    private static final List<Voo> voos = new ArrayList<>();
    private static final List<Passageiro> passageiros = new ArrayList<>();
    private static final List<Venda> vendas = new ArrayList<>();

    public static Passageiro cadastrarPassageiro(String nome) {
        while (true) {
            String codigo = gerarCodigo("PAS");
            if (passageiros.stream().noneMatch(p -> p.getCodigo().equals(codigo))) {
                Passageiro passageiro = new Passageiro(codigo, nome);
                passageiros.add(passageiro);
                return passageiro;
            }
        }
    }

    public static Voo cadastrarVoo(String codigo, String origem, String destino, LocalDateTime partida, int capacidade, BigDecimal tarifa) {
        if (voos.stream().anyMatch(voo -> voo.getCodigo().equalsIgnoreCase(codigo))) {
            throw new IllegalArgumentException("Já existe um voo com o código " + codigo + ".");
        }
        Voo voo = new Voo(codigo, origem, destino, partida, capacidade, tarifa);
        voos.add(voo);
        return voo;
    }

    private static String gerarCodigo(String prefixo) {
        // gera um número de até 5 dígitos e coloca num StringBuilder
        StringBuilder codigo = new StringBuilder(String.valueOf(RandomGenerator.getDefault().nextInt(1, 100000)));
        // adiciona zeros até a string ter 5 dígitos caso não tenha
        while (codigo.length() < 5) {
            // insere "0" no índice 0.
            codigo.insert(0, "0");
        }
        codigo.insert(0, prefixo);
        return codigo.toString();
    }
}
