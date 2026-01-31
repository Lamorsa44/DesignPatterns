package behavioral.state;

public abstract class PlayerState {
    protected final MediaPlayer player;

    protected PlayerState(MediaPlayer player) {
        this.player = player;
    }

    public abstract void pressButton();
}
