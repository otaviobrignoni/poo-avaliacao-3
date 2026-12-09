package poo.avaliacao.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;

public class Voo {

    private static int contador = 0;
    private static final DateTimeFormatter FORMATO_PARTIDA
            = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm", Locale.forLanguageTag("pt-BR"));

    private final int id;
    private final String origem;
    private final String destino;
    private final LocalDateTime partida;
    private final int capacidade;
    BigDecimal tarifa;

    public Voo(String origem, String destino, String partida, int capacidade) {
        id = ++contador;
        this.origem = origem;
        this.destino = destino;
        this.partida = lerPartida(partida);
        this.capacidade = capacidade;
    }

    private static LocalDateTime lerPartida(String partida) {
        try {
            return LocalDateTime.parse(partida.trim(), FORMATO_PARTIDA);
        } catch (DateTimeParseException formatoBrasileiroInvalido) {
            try {
                return LocalDateTime.parse(partida.trim());
            } catch (DateTimeParseException formatoIsoInvalido) {
                throw new IllegalArgumentException(
                        "Data e hora inválidas. Use o formato dd/MM/yyyy HH:mm.", formatoBrasileiroInvalido);
            }
        }
    }

    public LocalDateTime getPartida() {
        return partida;
    }

    public String getPartidaFormatada() {
        return partida.format(FORMATO_PARTIDA);
    }

    public int getId() {
        return id;
    }

    public String getOrigem() {
        return origem;
    }

    public String getDestino() {
        return destino;
    }

    public int getCapacidade() {
        return capacidade;
    }
}
