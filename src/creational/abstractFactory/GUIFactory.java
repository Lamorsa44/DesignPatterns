package creational.abstractFactory;

public interface GUIFactory {
    interface Button {}
    interface CheckBox {}

    Button createButton();
    CheckBox createCheckBox();
}
