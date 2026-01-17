package structural.decorator;

public class House {
    static void main() {
        var room = new BasicRoom();
        room.printFurniture();
        System.out.println();

        var couch = new CouchRoom(room);
        couch.printFurniture();
        System.out.println();

        var table = new TableRoom(couch);
        table.printFurniture();
    }
}
