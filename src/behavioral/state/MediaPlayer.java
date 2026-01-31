package behavioral.state;

public class MediaPlayer {
    private PlayerState state;

    public MediaPlayer() {
        this.state = new PauseState(this);
    }

    public void pressButton() {
        state.pressButton();
    }

    public void setState(PlayerState state) {
        this.state = state;
    }
}
