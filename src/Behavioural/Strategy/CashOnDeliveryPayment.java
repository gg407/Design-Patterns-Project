package Behavioural.Strategy;

// الاستراتيجية الثانية: الدفع عند الاستلام
class CashOnDeliveryPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("سيتم تحصيل " + amount + " نقداً عند الاستلام من المندوب.");
    }
}