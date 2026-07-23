package Structural.Bridge;

class RegularShipping implements ShippingMethod {
    public void deliver(String name) {
        System.out.println("شحن عادي لـ " + name + " خلال 5 أيام.");
    }
}
