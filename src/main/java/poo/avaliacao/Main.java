package poo.avaliacao;

public class Main {
    static void main() {
        String opcao = exibirMenu();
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
}
