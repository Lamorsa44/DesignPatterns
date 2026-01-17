package structural.composite;

import java.util.ArrayList;
import java.util.List;

public class Song implements Playable {
    private final List<Note> notes = new ArrayList<>();

    public void addNote(Note note) {
        notes.add(note);
    }

    @Override
    public void play() {
        notes.forEach(Note::play);
    }
}
