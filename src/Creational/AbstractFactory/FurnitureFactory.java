package Creational.AbstractFactory;

// المصنع المجرد الكبير
interface FurnitureFactory {
    Chair createChair();
    Sofa createSofa();
}