package behavioral.memento;

public class Item {

    private int price;
    private ItemMemento memento;

    public Item(int price) {
        this.price = price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getPrice() {
        return price;
    }

    public void save() {
        memento = new ItemMemento(price);
    }

    public void undo() {
        if (memento != null) {
            price = memento.price();
        }
    }
}
