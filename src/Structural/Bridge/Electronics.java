package Structural.Bridge;

class Electronics extends Product {
    public Electronics(String name, ShippingMethod sm) { super(name, sm); }

    void processOrder() {
        System.out.print("معالجة طلب جهاز إلكتروني: ");
        shippingMethod.deliver(name);
    }
}