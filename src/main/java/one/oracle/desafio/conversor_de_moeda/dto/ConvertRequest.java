package one.oracle.desafio.conversor_de_moeda.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record ConvertRequest(
        @NotBlank String from,
        @NotBlank String to,
        @NotNull BigDecimal amount
) {
}
