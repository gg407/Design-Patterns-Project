package Structural.Decorator;

// المنتج الأساسي
class BaseProduct implements OrderItem {
    public String getDetails() { return "هاتف آيفون"; }
    public double getPrice() { return 1000.0; }
}