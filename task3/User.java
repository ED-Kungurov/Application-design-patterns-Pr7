public class User implements IUser {
    String name;
    IMediator room;
    public User(IMediator room, String name){
        this.room = room;
        this.name = name;
    }
    @Override
    public void sendMessage(String message, User user){
        room.doMediatorWork(message, user);
    }
}
