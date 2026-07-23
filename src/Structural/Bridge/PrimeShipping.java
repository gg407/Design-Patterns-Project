package Structural.Bridge;

class PrimeShipping implements ShippingMethod {
    public void deliver(String name) {
        System.out.println("شحن سريع (Prime) لـ " + name + " خلال 24 ساعة.");
    }
}