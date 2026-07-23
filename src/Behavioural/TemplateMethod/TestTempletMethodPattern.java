package Behavioural.TemplateMethod;

public class TestTempletMethodPattern {
    public static void main(String[] args) {
        System.out.println("--- معالجة طلب محلي ---");
        OrderProcessTemplate localOrder = new LocalOrder();
        localOrder.processOrder(); // استدعاء القالب الثابت

        System.out.println("\n--- معالجة طلب دولي ---");
        OrderProcessTemplate internationalOrder = new InternationalOrder();
        internationalOrder.processOrder(); // نفس القالب بترتيبه الإلزامي
    }
}
