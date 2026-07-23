package Behavioural.Mediator;

public class TestMediatorPattern {
    public static void main(String[] args) {

        ChatMediator chatRoom = new ChatRoom();

        User client = new ChatUser(chatRoom, "أحمد (العميل)");
        User agent = new ChatUser(chatRoom, "سارة (الدعم الفني)");

        chatRoom.addUser(client);
        chatRoom.addUser(agent);

        // العميل يرسل رسالة، تصل لسارة عبر الـ Mediator تلقائياً
        client.send("مرحباً، لدي مشكلة في الشحنة.");

        // سارة ترد، وتصل لأحمد عبر الـ Mediator
        agent.send("أهلاً بك يا فندم، اترك لي رقم الطلب.");
    }
}
