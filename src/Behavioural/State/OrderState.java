package Behavioural.State;

// واجهة الحالة
interface OrderState {
    void cancelOrder(OrderContext context);
}