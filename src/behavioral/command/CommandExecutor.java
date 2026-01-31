package behavioral.command;

import java.util.ArrayDeque;
import java.util.Queue;

public class CommandExecutor {
    private final Queue<Command> commands = new ArrayDeque<>();

    public void addCommand(Command command) {
        commands.add(command);
    }

    public void executeCommands() {
        commands.forEach(Command::execute);
    }
}
