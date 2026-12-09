package poo.avaliacao.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Voo {
    private String codigo;
    private String origem;
    private String destino;
    private LocalDateTime partida;
    private int capacidade;
    BigDecimal tarifa;
}
