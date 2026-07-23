package Structural.Facade;

// الـ Facade المبسط
class AmazonCheckoutFacade {
    private InventoryService inventory = new InventoryService();
    private PaymentService payment = new PaymentService();
    private ShippingService shipping = new ShippingService();

    public void checkout(int itemId) {
        inventory.decrementStock(itemId);
        payment.chargeCard();
        shipping.createLabel();
        System.out.println("تمت العملية! العميل يرى شاشة 'تم الشراء بنجاح' فقط.");
    }
}