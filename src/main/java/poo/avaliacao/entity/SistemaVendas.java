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

        List<Venda> confirmadas = vendasConfirmadasPorVoo(voo);
        if (confirmadas.stream().anyMatch(venda -> venda.getPassageiro() == passageiro)) {
            throw new IllegalArgumentException("Este passageiro já tem uma venda confirmada para o voo.");
        }
        if (confirmadas.size() >= voo.getCapacidade()) {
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

    public static List<Venda> consultarVendasPorVoo(String codigo) {
        Voo voo = buscarVoo(codigo);
        return vendas.stream().filter(venda -> venda.getVoo() == voo).toList();
    }

    public static List<Venda> consultarVendasPorPassageiro(String codigo) {
        Passageiro passageiro = buscarPassageiro(codigo);
        return vendas.stream().filter(venda -> venda.getPassageiro() == passageiro).toList();
    }

    public static Venda cancelarVenda(String codigo) {
        Venda venda = vendas.stream().filter(v -> v.getCodigo().equalsIgnoreCase(codigo)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Venda não encontrada."));
        if (venda.isCancelada()) {
            throw new IllegalArgumentException("A venda já está cancelada.");
        }
        venda.cancelar();
        return venda;
    }

    public static ResumoVoo resumirVoo(String codigo) {
        Voo voo = buscarVoo(codigo);
        List<Venda> confirmadas = vendasConfirmadasPorVoo(voo);
        int ocupados = confirmadas.size();
        BigDecimal total = BigDecimal.ZERO;
        for (Venda venda : confirmadas) {
            total = total.add(venda.getValor());
        }
        return new ResumoVoo(voo.getCodigo(), ocupados, voo.getCapacidade() - ocupados, total);
    }

    public record ResumoVoo(String codigoVoo, int assentosOcupados, int assentosDisponiveis, BigDecimal totalVendas) {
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

    private static List<Venda> vendasConfirmadasPorVoo(Voo voo) {
        return vendas.stream().filter(venda -> venda.getVoo() == voo && !venda.isCancelada()).toList();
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
