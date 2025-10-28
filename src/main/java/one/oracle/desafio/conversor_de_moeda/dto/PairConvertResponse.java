package one.oracle.desafio.conversor_de_moeda.dto;

import java.math.BigDecimal;

public record PairConvertResponse(
        String result,
        String base_code,
        String target_code,
        BigDecimal conversion_rate,
        BigDecimal conversion_result
) {
}
