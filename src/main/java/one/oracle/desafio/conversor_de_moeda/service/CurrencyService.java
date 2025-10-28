package one.oracle.desafio.conversor_de_moeda.service;


import one.oracle.desafio.conversor_de_moeda.client.ExchangeClient;
import one.oracle.desafio.conversor_de_moeda.dto.ConvertResponse;
import one.oracle.desafio.conversor_de_moeda.dto.LatestRatesResponse;
import one.oracle.desafio.conversor_de_moeda.dto.PairConvertResponse;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class CurrencyService {

    private final ExchangeClient client;

    public CurrencyService(ExchangeClient client) {
        this.client = client;
    }

    public ConvertResponse convert(String from, String to, BigDecimal amount) {
        String F = from.toUpperCase();
        String T = to.toUpperCase();

        PairConvertResponse pair = client.pair(F, T, amount.toEngineeringString());
        if (pair != null && "sucess".equalsIgnoreCase(pair.result())
                && pair.conversion_rate() != null && pair.conversion_result() != null) {
            return new ConvertResponse(
                    F, T, amount,
                    pair.conversion_rate(),
                    pair.conversion_result().setScale(4, RoundingMode.HALF_UP)
            );
        }

        LatestRatesResponse latest = client.latest(F);
        if (latest == null || latest.conversion_rates() == null || !latest.conversion_rates().containsKey(T)){
            throw new IllegalArgumentException("Moeda de Destino Inválida: " + T);
        }

        BigDecimal rate = latest.conversion_rates().get((T));
        BigDecimal result = amount.multiply(rate).setScale(4, RoundingMode.HALF_UP);

        return new ConvertResponse(F, T, amount, rate, result);

    }

    @Cacheable("latestRates")
    public LatestRatesResponse getLatestRates(String base) {
        System.out.println("chamando API " + base);
        return client.latest(base.toUpperCase());
    }
}
