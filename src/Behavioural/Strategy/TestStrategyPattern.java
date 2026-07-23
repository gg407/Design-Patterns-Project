package Behavioural.Strategy;

public class TestStrategyPattern {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        double total = 2500.0;

        // العميل اختار يدفع بالفيزا
        System.out.println("--- السيناريو الأول: الدفع بالبطاقة ---");
        cart.setPaymentStrategy(new CreditCardPayment());
        cart.checkout(total);

        // العميل غير رأيه في آخر ثانية واختار دفع عند الاستلام
        System.out.println("\n--- السيناريو الثاني: تغيير الطريقة في الـ Runtime ---");
        cart.setPaymentStrategy(new CashOnDeliveryPayment());
        cart.checkout(total);
    }
}
