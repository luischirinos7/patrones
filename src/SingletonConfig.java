public class SingletonConfig {
    private static SingletonConfig instancia;
    private String modo;

    private SingletonConfig() {
        modo = "Producción";
    }

    public static SingletonConfig getInstancia() {
        if (instancia == null) {
            instancia = new SingletonConfig();
        }
        return instancia;
    }

    public String getModo() {
        return modo;
    }
}
