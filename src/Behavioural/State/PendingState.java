package Behavioural.State;

// الحالة الأولى: قيد المراجعة
class PendingState implements OrderState {
    @Override
    public void cancelOrder(OrderContext context) {
        System.out.println("تم إلغاء الطلب بنجاح واسترداد الأموال.");
        // هنا يمكن تغيير الحالة إلى CancelledState لو رغبنا
    }
}
