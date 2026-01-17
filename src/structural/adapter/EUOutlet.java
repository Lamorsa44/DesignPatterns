package structural.adapter;

public class EUOutlet {
    private EUOutlet() {}

    public static void connect(EUConnector euConnector) {
        euConnector.connect();
    }
}
