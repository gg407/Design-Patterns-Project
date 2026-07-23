package Behavioural.State;

public class TestStatePattern {
    public static void main(String[] args) {
        OrderContext order = new OrderContext(); // بيبدأ تلقائياً بحالة Pending

        // محاولة الإلغاء وهو Pending (مقبول)
        System.out.println("--- الطلب ما زال قيد المراجعة ---");
        order.clickCancel();

        // هنغير حالة الطلب كأن المندوب استلمه وشحنه
        System.out.println("\n--- تم تحديث حالة الطلب إلى 'مشحون' ---");
        order.setState(new ShippedState());

        // محاولة الإلغاء وهو Shipped (مرفوض) بنفس الدالة!
        order.clickCancel();
    }
}
