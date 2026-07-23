package Behavioural.State;

// الحالة الثانية: تم الشحن
class ShippedState implements OrderState {
    @Override
    public void cancelOrder(OrderContext context) {
        System.out.println("عذراً، لا يمكن إلغاء الطلب تلقائياً لأن الشحنة في الطريق مع المندوب!");
    }
}
