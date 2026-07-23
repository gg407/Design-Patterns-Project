package Creational.FactoryMethod;

// المصنع الرئيسي
abstract class PizzaStore {
    // دالة المصنع السحرية
    abstract Pizza createPizza();

    public void orderPizza() {
        Pizza pizza = createPizza(); // مش عارفين نوعها إيه هنا!
        pizza.prepare();
    }
}