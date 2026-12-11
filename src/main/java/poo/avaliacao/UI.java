package poo.avaliacao;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.StringJoiner;

import poo.avaliacao.entity.Passageiro;
import poo.avaliacao.entity.SistemaVendas;
import poo.avaliacao.entity.SistemaVendas.ResumoVoo;
import poo.avaliacao.entity.Venda;
import poo.avaliacao.entity.Voo;

final class UI {
    private enum Menu {
        PRINCIPAL, VENDAS, CONSULTAS
    }

    static void executar() {
        Menu menu = Menu.PRINCIPAL;
        String mensagem = "";

        while (true) {
            String opcao = exibirMenu(menu, mensagem);
            if (opcao == null) {
                return;
            }

            mensagem = "";
            if (opcao.equals("0")) {
                if (menu == Menu.PRINCIPAL) {
                    return;
                }
                menu = menu == Menu.CONSULTAS ? Menu.VENDAS : Menu.PRINCIPAL;
                continue;
            }

            try {
                switch (menu) {
                    case PRINCIPAL -> {
                        switch (opcao) {
                            case "1" -> mensagem = cadastrarVoo();
                            case "2" -> mensagem = cadastrarPassageiro();
                            case "3" -> menu = Menu.VENDAS;
                            case "4" -> mensagem = exibirResumoPorVoo();
                            default -> mensagem = "Opção inválida.";
                        }
                    }
                    case VENDAS -> {
                        switch (opcao) {
                            case "1" -> mensagem = registrarVenda();
                            case "2" -> mensagem = cancelarVenda();
                            case "3" -> menu = Menu.CONSULTAS;
                            default -> mensagem = "Opção inválida.";
                        }
                    }
                    case CONSULTAS -> mensagem = switch (opcao) {
                        case "1" -> consultarPorVoo();
                        case "2" -> consultarPorPassageiro();
                        default -> "Opção inválida.";
                    };
                }
            } catch (AcaoCancelada e) {
                mensagem = "Ação cancelada.";
            } catch (IllegalArgumentException e) {
                mensagem = e.getMessage();
            }
        }
    }

    private static String exibirMenu(Menu menu, String mensagem) {
        clear();
        IO.println(switch (menu) {
            case PRINCIPAL -> """
                    =========== Sweet Flight ===========
                    1. Cadastrar voo
                    2. Cadastrar passageiro
                    3. Vendas
                    4. Exibir resumo por voo
                    0. Sair""";
            case VENDAS -> """
                    ============== Vendas ==============
                    1. Registrar venda
                    2. Cancelar venda
                    3. Consultar vendas
                    0. Voltar""";
            case CONSULTAS -> """
                    ============ Consultas =============
                    1. Por voo
                    2. Por passageiro
                    0. Voltar""";
        });
        desenharLinha();
        if (!mensagem.isBlank()) {
            IO.println(mensagem);
            desenharLinha();
        }
        return IO.readln("Opção: ");
    }

    private static String cadastrarVoo() {
        msgVoltar();
        String codigo = lerStringValida("Digite o código do voo: ");
        String origem = lerStringValida("Digite a origem do voo: ");
        String destino = lerStringValida("Digite o destino do voo: ");
        LocalDateTime partida = lerPartida();
        int capacidade = lerInteiroPositivo("Digite a capacidade do avião: ");
        BigDecimal tarifa = lerDecimalValido("Digite a tarifa do voo: ");
        Voo voo = SistemaVendas.cadastrarVoo(codigo, origem, destino, partida, capacidade, tarifa);
        return "Voo cadastrado. Código: " + voo.getCodigo() + ", Partida: " + voo.getPartidaFormatada();
    }

    private static String cadastrarPassageiro() {
        msgVoltar();
        String nome = lerStringValida("Digite o nome do passageiro: ");
        Passageiro passageiro = SistemaVendas.cadastrarPassageiro(nome);
        return "Passageiro cadastrado. Código: " + passageiro.getCodigo();
    }

    private static String registrarVenda() {
        msgVoltar();
        if (SistemaVendas.getVoos().isEmpty() || SistemaVendas.getPassageiros().isEmpty()) {
            return "Cadastre pelo menos um voo e um passageiro antes de registrar uma venda.";
        }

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

        String valor = formatarValor(voo.getTarifa());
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
    }

    private static String cancelarVenda() {
        msgVoltar();
        desenharLinha("Passageiros cadastrados");
        for (Venda venda : SistemaVendas.getVendas()) {
            IO.println(venda.getCodigo() + " - " + venda.getPassageiro().getNome());
        }
        String codigo = lerStringValida("Digite o código da venda: ");
        Venda venda = SistemaVendas.cancelarVenda(codigo);
        return "Venda " + venda.getCodigo() + " cancelada.";
    }

    private static String consultarPorVoo() {
        msgVoltar();
        desenharLinha("Voos cadastrados");
        for (Voo voo : SistemaVendas.getVoos()) {
            IO.println(voo.getCodigo() + " - " + voo.getOrigem() + " → " + voo.getDestino());
        }
        String codigo = lerStringValida("Digite o código do voo: ");
        return formatarVendas(SistemaVendas.consultarVendasPorVoo(codigo), "Não há vendas para este voo.");
    }

    private static String consultarPorPassageiro() {
        msgVoltar();
        desenharLinha("Passageiros cadastrados");
        for (Passageiro passageiro : SistemaVendas.getPassageiros()) {
            IO.println(passageiro.getCodigo() + " - " + passageiro.getNome());
        }
        String codigo = lerStringValida("Digite o código do passageiro: ");
        return formatarVendas(SistemaVendas.consultarVendasPorPassageiro(codigo), "Não há vendas para este passageiro.");
    }

    private static String exibirResumoPorVoo() {
        msgVoltar();
        desenharLinha("Voos cadastrados");
        for (Voo voo : SistemaVendas.getVoos()) {
            IO.println(voo.getCodigo() + " - " + voo.getOrigem() + " → " + voo.getDestino());
        }
        String codigo = lerStringValida("Digite o código do voo: ");
        ResumoVoo resumo = SistemaVendas.resumirVoo(codigo);
        return "Voo: " + resumo.codigoVoo()
                + "\nAssentos ocupados: " + resumo.assentosOcupados()
                + "\nAssentos disponíveis: " + resumo.assentosDisponiveis()
                + "\nTotal das vendas confirmadas: " + formatarValor(resumo.totalVendas());
    }

    private static String formatarVendas(List<Venda> vendas, String mensagemVazia) {
        if (vendas.isEmpty()) {
            return mensagemVazia;
        }

        StringJoiner resultado = new StringJoiner("\n");
        for (Venda venda : vendas) {
            Passageiro passageiro = venda.getPassageiro();
            String situacao = venda.isCancelada() ? "Cancelada" : "Confirmada";
            resultado.add("Venda: " + venda.getCodigo() + " | Voo: " + venda.getVoo().getCodigo()
                    + " | Passageiro: " + passageiro.getNome() + " (" + passageiro.getCodigo() + ")"
                    + " | Valor: " + formatarValor(venda.getValor()) + " | Situação: " + situacao);
        }
        return resultado.toString();
    }

    private static String formatarValor(BigDecimal valor) {
        return NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR")).format(valor);
    }

    private static void msgVoltar() {
        clear();
        IO.println("Digite /voltar para retornar ao menu.");
    }

    private static void desenharLinha() {
        IO.println("====================================");
    }

    private static void desenharLinha(String texto) {
        desenharLinha();
        IO.println(texto);
    }

    private static void clear() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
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

    private static int lerInteiroPositivo(String mensagem) {
        while (true) {
            String entrada = lerStringValida(mensagem);
            try {
                int valor = Integer.parseInt(entrada);
                if (valor > 0) {
                    return valor;
                }
                desenharLinha("O número deve ser maior que zero.");
            } catch (NumberFormatException e) {
                desenharLinha("Digite um número inteiro válido.");
            }
        }
    }

    private static String lerStringValida(String mensagem) {
        while (true) {
            desenharLinha();
            String entrada = lerEntrada(mensagem);
            if (!entrada.isBlank()) {
                return entrada;
            }
            desenharLinha("Entrada não pode ser vazia.");
        }
    }

    private static BigDecimal lerDecimalValido(String mensagem) {
        while (true) {
            desenharLinha();
            try {
                String entrada = lerEntrada(mensagem);
                if (!entrada.isBlank()) {
                    entrada = entrada.replace(',', '.');
                    if (entrada.matches("^\\d+(\\.\\d{1,2})?$")) {
                        BigDecimal valor = new BigDecimal(entrada);
                        if (valor.signum() > 0) {
                            return valor;
                        }
                    }
                }
                throw new NumberFormatException("Digite um número positivo válido até duas casas decimais.");
            } catch (NumberFormatException e) {
                desenharLinha(e.getMessage());
            }
        }
    }

    private static String lerEntrada(String mensagem) {
        String entrada = IO.readln(mensagem);
        if (entrada == null || entrada.strip().equalsIgnoreCase("/voltar")) {
            throw new AcaoCancelada();
        }
        return entrada.strip();
    }

    private static final class AcaoCancelada extends RuntimeException {
    }
}
