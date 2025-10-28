package one.oracle.desafio.conversor_de_moeda;

import javafx.application.Application;
import one.oracle.desafio.conversor_de_moeda.ui.AppContext;
import one.oracle.desafio.conversor_de_moeda.ui.FxApp;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
@EnableCaching
public class ConversorDeMoedaApplication {

	public static void main(String[] args) {

        ApplicationContext ctx = SpringApplication.run(ConversorDeMoedaApplication.class, args);
        AppContext.set(ctx);
        new Thread(() -> Application.launch(FxApp.class)).start();

	}

}
