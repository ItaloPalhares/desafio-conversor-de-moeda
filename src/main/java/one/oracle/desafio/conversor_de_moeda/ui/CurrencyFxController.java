package one.oracle.desafio.conversor_de_moeda.ui;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import one.oracle.desafio.conversor_de_moeda.dto.ConvertResponse;
import one.oracle.desafio.conversor_de_moeda.dto.LatestRatesResponse;
import one.oracle.desafio.conversor_de_moeda.service.CurrencyService;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.net.URL;
import java.util.*;
import java.util.stream.Collectors;

@Component
public class CurrencyFxController implements Initializable {

    private final CurrencyService service;

    public CurrencyFxController(CurrencyService service) {
        this.service = service;
    }
    @FXML private ComboBox<String> fromCombo;
    @FXML private ComboBox<String> toCombo;
    @FXML private TextField amountField;
    @FXML private Button convertButton;
    @FXML private Label resultLabel;
    @FXML private ListView<String> top5List;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Set<String> POPULARES = Set.of(
                "EUR","GBP","CHF","JPY","CAD","AUD","NZD","CNY","BRL","USD"
        );
        try {
            LatestRatesResponse latest = service.getLatestRates("USD");

            Map<String, BigDecimal> rates = latest.conversion_rates();
            List<String> currencies = new ArrayList<>(rates.keySet());
            Collections.sort(currencies); // alfabético

            fromCombo.getItems().setAll(currencies);
            toCombo.getItems().setAll(currencies);

            fromCombo.getSelectionModel().select("USD");
            toCombo.getSelectionModel().select("BRL");

            var top5 = rates.entrySet().stream()
                    .filter(e -> POPULARES.contains(e.getKey()))
                    .filter(e -> !"USD".equalsIgnoreCase(e.getKey()))
                    .sorted(Map.Entry.comparingByValue()) // menor taxa primeiro (unidade “mais forte”)
                    .limit(5)
                    .toList();

            top5List.getItems().clear();
            for (var e : top5) {
                top5List.getItems().add(e.getKey() + " — taxa " + e.getValue());
            }
            // ação do botão
            convertButton.setOnAction(ev -> onConvert());
        } catch (Exception ex) {
            showError("Falha ao carregar taxas iniciais: " + ex.getMessage());
        }

    }
    /** Converte usando o service e mostra o resultado. */
    private void onConvert() {
        try {
            String from = fromCombo.getValue();
            String to   = toCombo.getValue();

            if (from == null || to == null) {
                showWarn("Selecione moedas válidas.");
                return;
            }

            BigDecimal amount = new BigDecimal(amountField.getText().trim());
            ConvertResponse resp = service.convert(from, to, amount);

            resultLabel.setText(
                    String.format("%.2f %s → %.2f %s (taxa %.4f)",
                            resp.amount(), resp.from(),
                            resp.result(), resp.to(),
                            resp.rate()
                    )
            );

        } catch (NumberFormatException nfe) {
            showWarn("Valor inválido. Use números (ex.: 123.45).");
        } catch (Exception ex) {
            showError("Erro na conversão: " + ex.getMessage());
        }
    }
    private void showWarn(String msg) {
        showAlert(Alert.AlertType.WARNING, "Aviso", msg);
    }

    private void showError(String msg) {
        showAlert(Alert.AlertType.ERROR, "Erro", msg);
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert a = new Alert(type);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}
