package Behavioural.ChainOfResponsibility;

// الحلقة الثالثة: معالجة الدفع
class PaymentHandler extends OrderHandler {
    @Override
    public void handle(String orderId, double amount) {
        System.out.println("3. معالجة الدفع: تم سحب المبلغ " + amount + " بنجاح. اكتملت السلسلة.");
    }
}
