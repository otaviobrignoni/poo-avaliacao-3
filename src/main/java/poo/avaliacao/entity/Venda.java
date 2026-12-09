package poo.avaliacao.entity;

import java.math.BigDecimal;

public class Venda {
    private String codigo;
    private Voo voo;
    private Passageiro passageiro;
    private BigDecimal valor;
    private boolean cancelada;

    public Venda(String codigo, Voo voo, Passageiro passageiro, BigDecimal valor) {
        this.codigo = codigo;
        this.voo = voo;
        this.passageiro = passageiro;
        this.valor = valor;
        this.cancelada = false;
    }

    public String getCodigo() {
        return codigo;
    }

    public Voo getVoo() {
        return voo;
    }

    public Passageiro getPassageiro() {
        return passageiro;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void cancelar(){
        cancelada = true;
    }

    public boolean isCancelada() {
        return cancelada;
    }
}
