package Behavioural.ChainOfResponsibility;

public class TestChainofResponsibilityPattern {
    public static void main(String[] args) {
        // 1. تجهيز حلقات السلسلة
        OrderHandler fraudCheck = new FraudCheckHandler();
        OrderHandler stockCheck = new StockCheckHandler();
        OrderHandler payment = new PaymentHandler();

        // 2. ربط السلسلة ببعضها (ترتيب الفلاتر)
        fraudCheck.setNextHandler(stockCheck);
        stockCheck.setNextHandler(payment);

        // 3. تمرير طلب سليم (قيمته عادية)
        System.out.println("--- تجربة طلب سليم ---");
        fraudCheck.handle("ORD-123", 450.0);

        // 4. تمرير طلب مشبوه (قيمته ضخمة) هيرفض من أول فلتر
        System.out.println("\n--- تجربة طلب مشبوه ---");
        fraudCheck.handle("ORD-999", 15000.0);
    }
}
