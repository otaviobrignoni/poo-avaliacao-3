package poo.avaliacao;

import java.math.BigDecimal;

public class Util {
    public static void desenharLinha() {
        IO.println("====================================");
    }

    public static void desenharLinha(String texto) {
        IO.println("====================================");
        IO.println(texto);
    }

    public static void clear() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static int lerInteiroPositivo(String mensagem) {
        while (true) {
            desenharLinha();
            try {
                String entrada = lerEntrada(mensagem);
                if (!entrada.isBlank()) {
                    int valor = Integer.parseInt(entrada);
                    if (valor > 0) {
                        return valor;
                    }
                }
                throw new NumberFormatException("Digite um número inteiro positivo válido.");
            } catch (NumberFormatException e) {
                desenharLinha(e.getMessage());
            }
        }
    }

    public static String lerStringValida(String mensagem) {
        while (true) {
            desenharLinha();
            String entrada = lerEntrada(mensagem);
            if (!entrada.isBlank()) {
                return entrada;
            }
            desenharLinha("Entrada não pode ser vazia.");
        }
    }

    public static BigDecimal lerDecimalValido(String mensagem) {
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

    static final class CadastroCancelado extends RuntimeException {
    }

    private static String lerEntrada(String mensagem) {
        String entrada = IO.readln(mensagem);
        if (entrada == null || entrada.strip().equalsIgnoreCase("/voltar")) {
            throw new CadastroCancelado();
        }
        return entrada.strip();
    }
}

