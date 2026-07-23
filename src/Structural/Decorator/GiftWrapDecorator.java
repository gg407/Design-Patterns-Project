package Structural.Decorator;

// الإضافات الفردية
class GiftWrapDecorator extends OrderDecorator {

    public GiftWrapDecorator(OrderItem item) { super(item); }
    public String getDetails() { return item.getDetails() + " + تغليف هدايا مميز"; }
    public double getPrice() { return item.getPrice() + 5.0; }
}