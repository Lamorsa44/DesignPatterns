package creational.abstractFactory;

public class WinFactory implements GUIFactory {
    public static class WinButton implements Button {}
    public static class WinCheckBox implements CheckBox {}

    @Override
    public Button createButton() {
        return new WinButton();
    }

    @Override
    public CheckBox createCheckBox() {
        return new WinCheckBox();
    }
}
