package structural.decorator;

public class CouchRoom extends DecoratedRoom {
    public CouchRoom(Room room) {
        super(room);
    }

    @Override
    public void printFurniture() {
        super.printFurniture();
        System.out.println("Couch");
    }
}
