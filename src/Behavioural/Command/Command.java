package Behavioural.Command;

// واجهة الأمر
interface Command {
    void execute();
    void undo();
}
