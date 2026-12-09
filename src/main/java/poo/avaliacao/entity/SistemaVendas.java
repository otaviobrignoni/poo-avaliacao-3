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

    public static Voo buscarVoo(String codigo) {
        return voos.stream().filter(voo -> voo.getCodigo().equalsIgnoreCase(codigo)).findFirst().orElseThrow(() -> new IllegalArgumentException("Voo não encontrado."));
    }

    public static Passageiro buscarPassageiro(String codigo) {
        return passageiros.stream().filter(passageiro -> passageiro.getCodigo().equalsIgnoreCase(codigo)).findFirst().orElseThrow(() -> new IllegalArgumentException("Passageiro não encontrado."));
    }

    public static Venda cadastrarVenda(Voo voo, Passageiro passageiro) {
        if (!voos.contains(voo)) {
            throw new IllegalArgumentException("Voo não encontrado.");
        }
        if (!passageiros.contains(passageiro)) {
            throw new IllegalArgumentException("Passageiro não encontrado.");
        }

        int assentosOcupados = 0;
        for (Venda venda : vendas) {
            if (venda.getVoo() == voo && !venda.isCancelada()) {
                if (venda.getPassageiro() == passageiro) {
                    throw new IllegalArgumentException("Este passageiro já tem uma venda confirmada para o voo.");
                }
                assentosOcupados++;
            }
        }
        if (assentosOcupados >= voo.getCapacidade()) {
            throw new IllegalArgumentException("Voo lotado.");
        }

        while (true) {
            String codigo = gerarCodigo("VND");
            if (vendas.stream().noneMatch(v -> v.getCodigo().equals(codigo))) {
                Venda venda = new Venda(codigo, voo, passageiro, voo.getTarifa());
                vendas.add(venda);
                return venda;
            }
        }
    }

    public static List<Voo> getVoos() {
        return voos;
    }

    public static List<Passageiro> getPassageiros() {
        return passageiros;
    }

    public static List<Venda> getVendas() {
        return vendas;
    }

    private static String gerarCodigo(String prefixo) {
        // gera um número de até 4 dígitos e coloca num StringBuilder
        StringBuilder codigo = new StringBuilder(String.valueOf(RandomGenerator.getDefault().nextInt(1, 10000)));
        // adiciona zeros até a string ter 4 dígitos caso não tenha
        while (codigo.length() < 4) {
            // insere "0" no índice 0.
            codigo.insert(0, "0");
        }
        codigo.insert(0, prefixo);
        return codigo.toString();
    }
}
