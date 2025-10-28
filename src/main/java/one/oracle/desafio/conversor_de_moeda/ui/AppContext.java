package one.oracle.desafio.conversor_de_moeda.ui;

import org.springframework.context.ApplicationContext;

public class AppContext {
    private static ApplicationContext ctx;

    public static void set(ApplicationContext applicationContext) {
        ctx = applicationContext;
    }
    public static <T> T getBean(Class<T> type) {
        if (ctx == null) throw new IllegalStateException("Spring context ainda não está pronto.");
        return ctx.getBean(type);
    }
    public static Object getBean(String name) {
        if (ctx == null) throw new IllegalStateException("Spring context ainda não está pronto.");
        return ctx.getBean(name);
    }
}
