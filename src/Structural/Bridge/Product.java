package Structural.Bridge;

abstract class Product {
    protected ShippingMethod shippingMethod; // الجسر
    protected String name;

    protected Product(String name, ShippingMethod shippingMethod) {
        this.name = name;
        this.shippingMethod = shippingMethod;
    }
    abstract void processOrder();
}
