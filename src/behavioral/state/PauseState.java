package behavioral.state;

public class PauseState extends PlayerState {

    public PauseState(MediaPlayer mediaPlayer) {
        super(mediaPlayer);
    }

    @Override
    public void pressButton() {
        System.out.println("Playing");
        System.out.println("Displaying pause icon");
        player.setState(new PlayingState(player));
    }
}
