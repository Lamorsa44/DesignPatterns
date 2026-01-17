package creational.abstractFactory;

import java.util.Scanner;

public class Application {
    private GUIFactory factory;
    private GUIFactory.Button button;
    private GUIFactory.CheckBox checkBox;

    public Application(GUIFactory factory) {
        this.factory = factory;
    }

    static void main() {
        try (Scanner sc = new Scanner(System.in)) {
            Application app = new Application(switch (sc.next()) {
                case "win" -> new WinFactory();
                case "mac" -> new MacFactory();
                default -> throw new IllegalArgumentException();
            });
            app.createUI();
            app.paint();
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid OS");
        }
    }

    void createUI() {
        button = factory.createButton();
        checkBox = factory.createCheckBox();
    }

    void paint() {
        System.out.println(button.getClass().getSimpleName());
        System.out.println(checkBox.getClass().getSimpleName());
    }
}
