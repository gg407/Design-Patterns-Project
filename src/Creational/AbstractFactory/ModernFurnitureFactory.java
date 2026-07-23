package Creational.AbstractFactory;

// مصنع مودرن بينتج العائلة المودرن بس
class ModernFurnitureFactory implements FurnitureFactory {
    public Chair createChair() { return new ModernChair(); }
    public Sofa createSofa() { return new ModernSofa(); }
}