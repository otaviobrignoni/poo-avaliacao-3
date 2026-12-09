package poo.avaliacao;

import poo.avaliacao.entity.Passageiro;
import poo.avaliacao.entity.Voo;

public class Main {

    static void main() {

        while (true) {
            String opcao = exibirMenu();

            switch (opcao) {
                case "1" -> {
                    cadastroVoo();
                }
                case "2" -> {
                    cadastrarPassageiro();
                }
                case "3" -> {
                }
                case "4" -> {
                }
                case "5" -> {
                }
                case "6" -> {
                }
                case "7" -> {
                }
                case "0" ->
                    System.exit(0);
                default -> {
                }
            }
        }
    }

    private static String exibirMenu() {
        IO.println("""
                =========== Sweet Flight ===========
                1. Cadastrar voo
                2. Cadastrar passageiro
                3. Registrar venda
                4. Consultar vendas por voo
                5. Consultar vendas por passageiro
                6. Cancelar venda
                7. Exibir resumo por voo
                0. Sair
                ====================================
                """);
        return IO.readln("Opção: ");
    }

    private static Passageiro cadastrarPassageiro() {

        sout("Digite o nome do passageiro: ");
        String nome = IO.readln();

        return new Passageiro(nome);
    }

    private static Voo cadastroVoo() {
        clear();
        sout("Digite a origem do avião: ");
        String origem = IO.readln();

        sout("Digite o destino do avião: ");
        String destino = IO.readln();

        int capacidade = lerInteiroPositivo("Digite a capacidade do avião: ");

        while (true) {
            sout("Digite a data e hora da partida (dd/MM/yyyy HH:mm): ");
            String partida = IO.readln();

            try {
                Voo voo = new Voo(origem, destino, partida, capacidade);
                sout("Voo cadastrado. Partida: " + voo.getPartidaFormatada());
                return voo;
            } catch (IllegalArgumentException excecao) {
                sout(excecao.getMessage());
            }
        }
    }

    private static void clear() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private static void sout(String frase) {
        IO.println("====================================");
        IO.println(frase);
    }

    private static int lerInteiroPositivo(String mensagem) {
        while (true) {
            sout(mensagem);
            try {
                int valor = Integer.parseInt(IO.readln().trim());
                if (valor > 0) {
                    return valor;
                }
            } catch (NumberFormatException ignorada) {
            }
            sout("Digite um número inteiro positivo.");
        }

    }
}
