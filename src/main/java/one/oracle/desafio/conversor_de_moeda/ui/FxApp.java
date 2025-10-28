package one.oracle.desafio.conversor_de_moeda.ui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class FxApp extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/main.fxml"));
        // Controller criado via Spring (permite @Autowired lá dentro)
        loader.setControllerFactory(AppContext::getBean);

        Parent root = loader.load();
        Scene scene = new Scene(root, 500   , 350);
        scene.getStylesheets().add(getClass().getResource("/css/app.css").toExternalForm());
        stage.setTitle("Conversor de Moedas (JavaFX)");
        stage.setScene(scene);
        stage.show();
    }
}
