public class main3 {
    public static void main(String[] args) {
        ChatMediator room = new ChatMediator();
        User user1 = new User(room, "user1");
        User user2 = new User(room, "user2");
        user1.sendMessage("message1 ", user2);
        user2.sendMessage("message2 ", user1);
        user1.sendMessage("message3 ", user2);
        user2.sendMessage("message4 ", user1);
    }
}
//я не знаю как реализовать ChannelMediator