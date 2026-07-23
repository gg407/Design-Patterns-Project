package Behavioural.Mediator;

// واجهة الوسيط
interface ChatMediator {
    void sendMessage(String msg, User user);
    void addUser(User user);
}
