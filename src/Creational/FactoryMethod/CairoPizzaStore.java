package Creational.FactoryMethod;

// المصانع الفرعية اللي بتحدد النوع
class CairoPizzaStore extends PizzaStore {
    Pizza createPizza() { return new ChickenPizza(); }
}