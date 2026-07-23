package Behavioural.Mediator;

import java.util.ArrayList;
import java.util.List;

// الوسيط الفعلي (غرفة الشات)
class ChatRoom implements ChatMediator {
    private List<User> users = new ArrayList<>();

    @Override
    public void addUser(User user) {
        this.users.add(user);
    }

    @Override
    public void sendMessage(String msg, User sender) {
        for (User u : users) {
            // الوسيط يتأكد أن الرسالة لا تعود لنفس الشخص الذي أرسلها
            if (u != sender) {
                u.receive(msg);
            }
        }
    }
}
