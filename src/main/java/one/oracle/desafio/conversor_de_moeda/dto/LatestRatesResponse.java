package one.oracle.desafio.conversor_de_moeda.dto;

import java.math.BigDecimal;
import java.util.Map;

public record LatestRatesResponse(
        String result,
        String base_code,
        Map<String, BigDecimal> conversion_rates
) { }

