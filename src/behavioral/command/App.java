package behavioral.command;

public class App {
    static void main(String[] args) {
        var light = new Light();
        var executor = new CommandExecutor();
        light.isOn();
        executor.addCommand(new TurnOnCommand(light));
        executor.executeCommands();
        light.isOn();
        executor.addCommand(new TurnOffCommand(light));
        executor.executeCommands();
        light.isOn();
    }
}
