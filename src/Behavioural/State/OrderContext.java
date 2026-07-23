package Behavioural.State;


// الكائن الأساسي الذي يحتفظ بالحالة الحالية
class OrderContext {
    private OrderState currentState;

    public OrderContext() {
        this.currentState = new PendingState(); // الحالة الابتدائية
    }

    public void setState(OrderState state) {
        this.currentState = state;
    }

    public void clickCancel() {
        currentState.cancelOrder(this); // تفويض الأكواد لكائن الحالة الحالي
    }
}