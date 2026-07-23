package Behavioural.ChainOfResponsibility;

// الواجهة الأساسية لكل حلقة في السلسلة
abstract class OrderHandler {
    protected OrderHandler nextHandler;

    public void setNextHandler(OrderHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    public abstract void handle(String orderId, double amount);
}