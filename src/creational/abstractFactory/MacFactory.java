package creational.abstractFactory;

public class MacFactory implements GUIFactory {
    public static class MacButton implements Button {}
    public static class MacCheckBox implements CheckBox {}

    @Override
    public Button createButton() {
        return new MacButton();
    }

    @Override
    public CheckBox createCheckBox() {
        return new MacCheckBox();
    }
}
