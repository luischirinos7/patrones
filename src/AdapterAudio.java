public class AdapterAudio extends MP3Player {
    private WAVPlayer wav;

    public AdapterAudio(WAVPlayer wav) {
        this.wav = wav;
    }

    @Override
    public void reproducirMP3() {
        wav.reproducirWAV();
    }
}
