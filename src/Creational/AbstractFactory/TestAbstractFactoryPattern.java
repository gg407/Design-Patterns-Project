package Creational.AbstractFactory;

public class TestAbstractFactoryPattern {
    public static void main(String[] args) {
        // اخترنا نشتغل مع مصنع المودرن
        FurnitureFactory factory = new ModernFurnitureFactory();

        // المصنع بيطلع لنا الحاجات متناسقة مع بعضها توماتيك
        Chair myChair = factory.createChair();
        Sofa mySofa = factory.createSofa();

        myChair.sitOn(); // المخرج: كرسي مودرن
        mySofa.lieOn();   // المخرج: كنبة مودرن
    }
}
