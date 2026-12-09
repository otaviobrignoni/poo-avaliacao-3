package poo.avaliacao.entity;

public class Passageiro {

    private static int contador = 0;

    private final int codigo;
    private final String nome;

    public Passageiro(String nome) {
        this.codigo = ++contador;
        this.nome = nome;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

}
