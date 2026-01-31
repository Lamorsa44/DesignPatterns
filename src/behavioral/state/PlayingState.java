package behavioral.state;

public class PlayingState extends PlayerState {

    public PlayingState(MediaPlayer player) {
        super(player);
    }

    @Override
    public void pressButton() {
        System.out.println("Paused");
        System.out.println("Displaying play icon");
        player.setState(new PauseState(player));
    }
}
