package Behavioural.ChainOfResponsibility;

// الحلقة الأولى: التحقق من الأمان والاحتيال
class FraudCheckHandler extends OrderHandler {
    @Override
    public void handle(String orderId, double amount) {
        if (amount > 10000) { // مثال لشرط أمان بسيط
            System.out.println("طلب مشبوه بسبب القيمة العالية! يتم إيقاف السلسلة للمراجعة اليدوية.");
            return;
        }
        System.out.println("1. فحص الأمان ومكافحة الاحتيال: سليم.");
        if (nextHandler != null) nextHandler.handle(orderId, amount);
    }
}
