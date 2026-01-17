package structural.adapter;

public class Main {
    static void main() {
//        object adapter
        EUOutlet.connect(new EUConnector());
        EUOutlet.connect(new US2EUAdapter(new USConnector()));
    }
}
