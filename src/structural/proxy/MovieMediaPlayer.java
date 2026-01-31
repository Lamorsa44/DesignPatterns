package structural.proxy;

public class MovieMediaPlayer implements MediaPlayer {

    public MovieMediaPlayer() {
        loadVideo();
    }

    private void loadVideo() {
        System.out.println("Loading movie...");
    }

    @Override
    public void playMedia() {
        System.out.println("Playing video...");
    }
}
