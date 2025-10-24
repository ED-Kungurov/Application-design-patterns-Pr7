import java.util.ArrayList;

public class ChatMediator implements IMediator{
    @Override
    public void doMediatorWork(String message, User name) {
        System.out.println(message + "sent to " + name.name);
    }
}
