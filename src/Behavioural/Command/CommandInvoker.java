package Behavioural.Command;

// الـ Invoker: الكائن الذي يطلق الأمر (مثل الزر في النظام)
class CommandInvoker {
    private Command lastCommand;

    public void executeCommand(Command cmd) {
        this.lastCommand = cmd;
        cmd.execute();
    }

    public void clickUndo() {
        if (lastCommand != null) {
            lastCommand.undo();
        }
    }
}
