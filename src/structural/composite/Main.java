package structural.composite;

public class Main {
    static void main() {
        var song = new Song();
        var c = new Note('C');
        var d = new Note('D');
        var e = new Note('E');
        song.addNote(c);
        song.addNote(d);
        song.addNote(e);
        song.addNote(c);
        song.addNote(e);
        song.addNote(c);
        song.addNote(e);
        song.play();
    }
}
