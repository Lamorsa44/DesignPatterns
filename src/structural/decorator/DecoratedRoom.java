package structural.decorator;

public abstract class DecoratedRoom implements Room {
    protected Room room;

    public DecoratedRoom(Room room) {
        this.room = room;
    }

    @Override
    public void printFurniture() {
        room.printFurniture();
    }
}
