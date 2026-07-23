package Behavioural.ChainOfResponsibility;

// الحلقة الثانية: التحقق من المخزن
class StockCheckHandler extends OrderHandler {
    @Override
    public void handle(String orderId, double amount) {
        System.out.println("2. فحص المخزن: المنتجات متوفرة.");
        if (nextHandler != null) nextHandler.handle(orderId, amount);
    }
}