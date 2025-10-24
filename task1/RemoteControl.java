import java.util.ArrayList;

public class RemoteControl {
    ArrayList <ICommand> commands = new ArrayList<ICommand>();
    void doCommand(ICommand command) {
        commands.add(command);
    }
    void toNotDoCommand() {
        System.out.println("command undone ");
        commands.remove(commands.size()-1);

    }
    void allCommands() {
        for (ICommand command : commands) {
            command.execute();
        }
    }
}
