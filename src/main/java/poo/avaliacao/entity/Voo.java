package poo.avaliacao.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.*;
import java.util.Locale;

public class Voo {
    private static final DateTimeFormatter FORMATO_PARTIDA = DateTimeFormatter.ofPattern("dd/MM/uuuu HH:mm", Locale.forLanguageTag("pt-BR")).withResolverStyle(ResolverStyle.STRICT);

    private final String codigo;
    private final String origem;
    private final String destino;
    private final LocalDateTime partida;
    private final int capacidade;
    private final BigDecimal tarifa;

    public Voo(String codigo, String origem, String destino, LocalDateTime partida, int capacidade, BigDecimal tarifa) {
        this.codigo = codigo;
        this.origem = origem;
        this.destino = destino;
        this.partida = partida;
        this.capacidade = capacidade;
        this.tarifa = tarifa;
    }

    public static LocalDateTime lerPartida(String partida) {
        try {
            return LocalDateTime.parse(partida.trim(), FORMATO_PARTIDA);
        } catch (DateTimeParseException formatoBrasileiroInvalido) {
            try {
                return LocalDateTime.parse(partida.trim());
            } catch (DateTimeParseException formatoIsoInvalido) {
                throw new IllegalArgumentException("Data e hora inválidas. Use o formato dd/MM/yyyy HH:mm.", formatoBrasileiroInvalido);
            }
        }
    }

    public LocalDateTime getPartida() {
        return partida;
    }

    public String getPartidaFormatada() {
        return partida.format(FORMATO_PARTIDA);
    }

    public String getCodigo() {
        return codigo;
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

    public BigDecimal getTarifa() {
        return tarifa;
    }
}
