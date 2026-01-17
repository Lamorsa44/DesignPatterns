package structural.decorator;

public class TableRoom extends DecoratedRoom {
    public TableRoom(Room room) {
        super(room);
    }

    @Override
    public void printFurniture() {
        super.printFurniture();
        System.out.println("Table");
    }
}
