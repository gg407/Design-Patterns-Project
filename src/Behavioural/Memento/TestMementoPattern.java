package Behavioural.Memento;

public class TestMementoPattern {
    public static void main(String[] args) {
        ShoppingCartOriginator cart = new ShoppingCartOriginator();
        CartCaretaker history = new CartCaretaker();

        // 1. السلة فيها منتجات عادية بـ 200$
        cart.setState("منتجات بقيمة 200$");

        // 2. هنحفظ الحالة دي في الـ History قبل ما نجرب كود الخصم المشكوك فيه
        history.save(cart.saveToMemento());

        // 3. طبقنا كود الخصم فحصل خطأ وقيمة السلة بقت صفر أو باظت
        cart.setState("خطأ! السلة فارغة وقيمة المنتجات 0$ بسبب كراش كود الخصم.");

        // 4. استرجاع الحالة الأصلية فوراً لإنقاذ الموقف
        System.out.println("\n--- جاري عمل Rollback للحالة الآمنة السابقة ---");
        cart.restoreFromMemento(history.undo());
    }
}
