package one.oracle.desafio.conversor_de_moeda.controller;


import jakarta.validation.Valid;
import one.oracle.desafio.conversor_de_moeda.dto.ConvertRequest;
import one.oracle.desafio.conversor_de_moeda.dto.ConvertResponse;
import one.oracle.desafio.conversor_de_moeda.dto.LatestRatesResponse;
import one.oracle.desafio.conversor_de_moeda.service.CurrencyService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/currency")
public class CurrencyController {

    private final CurrencyService service;


    public CurrencyController(CurrencyService service) {
        this.service = service;
    }

    @PostMapping("/convert")
    public ConvertResponse convert (@Valid @RequestBody ConvertRequest req) {
        return service.convert(req.from(), req.to(), req.amount());
    }

    @GetMapping("/convert")
    public ConvertResponse convertGet(@RequestParam String from,
                                      @RequestParam String to,
                                      @RequestParam String amount){
        return service.convert(from, to, new java.math.BigDecimal(amount));
    }

    @GetMapping("/latest/{base}")
    public LatestRatesResponse latest(@PathVariable String base) {
        return service.getLatestRates(base);
    }

}
