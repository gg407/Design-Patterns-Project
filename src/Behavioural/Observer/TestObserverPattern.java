package Behavioural.Observer;

public class TestObserverPattern {
    public static void main(String[] args) {
        // المنتج المرقب (أيفون مثلاً)
        ProductSubject iPhone = new ProductSubject("iPhone 17 Pro");

        // العملاء المهتمين
        Customer customer1 = new Customer("محمد");
        Customer customer2 = new Customer("إيمان");

        // عمل Subscribe (تفعيل الجرس)
        iPhone.subscribe(customer1);
        iPhone.subscribe(customer2);

        System.out.println("الحالة الحالية: المنتج غير متوفر.");

        // فجأة المنتج وصل المخازن وتغيرت حالته
        System.out.println("\n--- تحديث حالة المخزن ---");
        iPhone.setInStock(true); // هذا السطر سيطلق الإشعارات فوراً للجميع
    }
}
