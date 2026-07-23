package Behavioural.Strategy;

// الاستراتيجية الأولى: الفيزا
class CreditCardPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("تم دفع " + amount + " باستخدام بطاقة الائتمان.");
    }
}
