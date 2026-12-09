package poo.avaliacao;

import static poo.avaliacao.Util.*;

public class Main {
    public static String mensagem = "";

    static void main() {
        while (true) {
            clear();
            String opcao = exibirMenu();
            if (opcao == null)
                return;
            try {
                switch (opcao) {
                    case "1" -> {
                        mensagem = Cadastro.cadastrarVoo();
                    }
                    case "2" -> {
                        mensagem = Cadastro.cadastrarPassageiro();
                    }
                    case "3" -> {
                        mensagem = Cadastro.registrarVenda();
                    }
                    case "4" -> {
                    }
                    case "5" -> {
                    }
                    case "6" -> {
                    }
                    case "7" -> {
                    }
                    case "0" -> System.exit(0);
                    default -> mensagem = "Opção inválida.";
                }
            } catch (AcaoCancelada e) {
                mensagem = "Ação cancelada.";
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
                ====================================""");
        if (!mensagem.isBlank()) {
            IO.println(mensagem);
            desenharLinha();
        }
        return IO.readln("Opção: ");
    }
}
