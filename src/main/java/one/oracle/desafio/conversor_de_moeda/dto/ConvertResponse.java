package one.oracle.desafio.conversor_de_moeda.dto;

import java.math.BigDecimal;

public record ConvertResponse(
        String from,
        String to,
        BigDecimal amount,
        BigDecimal rate,
        BigDecimal result
) {
}
