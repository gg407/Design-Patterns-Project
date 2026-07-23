package Structural.Decorator;

// الـ Decorator
abstract class OrderDecorator implements OrderItem {
    protected OrderItem item;
    public OrderDecorator(OrderItem item) { this.item = item; }
}
