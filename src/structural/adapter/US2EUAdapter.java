package structural.adapter;

public class US2EUAdapter extends EUConnector {
    private final USConnector usConnector;

    public US2EUAdapter(USConnector usConnector) {
        this.usConnector = usConnector;
    }

    @Override
    public void connect() {
        usConnector.connect();
    }
}
