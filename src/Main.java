public class Main {
    public static void main(String[] args) {

        SingletonConfig config = SingletonConfig.getInstancia();
        System.out.println("Modo del sistema: " + config.getModo());

        Strategy estrategia = new SumaStrategy();
        System.out.println("Suma: " + estrategia.operar(10, 5));

        estrategia = new RestaStrategy();
        System.out.println("Resta: " + estrategia.operar(10, 5));

        WAVPlayer wav = new WAVPlayer();
        AdapterAudio adaptador = new AdapterAudio(wav);
        adaptador.reproducirMP3();

        System.out.println("Fin del programa.");
    }
}
