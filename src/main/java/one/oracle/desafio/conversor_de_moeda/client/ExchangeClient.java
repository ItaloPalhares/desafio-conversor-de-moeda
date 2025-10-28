package one.oracle.desafio.conversor_de_moeda.client;

import one.oracle.desafio.conversor_de_moeda.dto.LatestRatesResponse;
import one.oracle.desafio.conversor_de_moeda.dto.PairConvertResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class ExchangeClient {

    private final WebClient webClient;
    private final String baseUrl;
    private final String apiKey;

    public ExchangeClient(WebClient webClient,
                          @Value("${exchangerate.api.base-url}") String baseUrl,
                          @Value("${exchangerate.api.APIkey}") String apiKey){
        if (apiKey == null || apiKey.isBlank()){
            throw new IllegalStateException("Propriedade 'exchangerate.api.key vazia");
        }
        this.webClient = webClient;
        this.baseUrl = baseUrl;
        this.apiKey = apiKey;

    }

    public LatestRatesResponse latest(String base){
        String url = String.format("%s/%s/latest/%s", baseUrl, apiKey, base);
        return webClient.get()
                .uri(url)
                .retrieve()
                .bodyToMono(LatestRatesResponse.class)
                .block();
    }


    public PairConvertResponse pair (String from, String to, String amount){
        String url = String.format("%s/%s/pair/%s/%s/%s", baseUrl, apiKey, from, to, amount);
        return webClient.get()
                .uri(url)
                .retrieve()
                .bodyToMono(PairConvertResponse.class)
                .block();
    }
















    //metodo criado só para realizar testes
    public String testConnection(String base){
        String url = String.format("%s/%s/latest/%s", baseUrl, apiKey, base);
        return webClient.get()
                .uri(url)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
