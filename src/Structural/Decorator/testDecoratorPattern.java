package Structural.Decorator;

public class testDecoratorPattern {
    public static void main(String[] args) {
        // منتج أساسي بدون أي إضافات
        OrderItem order = new BaseProduct();
        System.out.println(order.getDetails() + " -> السعر: $" + order.getPrice());

        // العميل قرر يضيف تغليف هدايا للمنتج ديناميكيًا أثناء الدفع
        order = new GiftWrapDecorator(order);
        System.out.println(order.getDetails() + " -> السعر بعد الإضافة: $" + order.getPrice());

        /* المخرجات المتوقعة:
           هاتف آيفون -> السعر: $1000.0
           هاتف آيفون + تغليف هدايا مميز -> السعر بعد الإضافة: $1005.0
        */
    }
}
