package Behavioural.Strategy;

// سلة المشتريات التي تستخدم الاستراتيجية
class ShoppingCart {
    private PaymentStrategy paymentStrategy;

    // تعيين الاستراتيجية المرغوبة في وقت التشغيل (Runtime)
    public void setPaymentStrategy(PaymentStrategy strategy) {
        this.paymentStrategy = strategy;
    }

    public void checkout(double totalAmount) {
        if (paymentStrategy == null) {
            System.out.println("رجاءً اختر طريقة الدفع أولاً!");
            return;
        }
        paymentStrategy.pay(totalAmount);
    }
}
