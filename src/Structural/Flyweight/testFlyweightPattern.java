package Structural.Flyweight;

public class testFlyweightPattern {
    public static void main(String[] args) {
        // مستخدم (أحمد) يتصفح كتاب معين
        ProductCatalogItem book1 = AmazonCatalog.getItem("Java Design Patterns", "O'Reilly");
        book1.viewProduct("User_Ahmed");

        // مستخدم آخر (سارة) تتصفح نفس الكتاب تمامًا
        // السيستم لن ينشئ كائن جديد للبيانات الثابتة في الذاكرة بل سيعيد استخدام المتاح
        ProductCatalogItem book2 = AmazonCatalog.getItem("Java Design Patterns", "O'Reilly");
        book2.viewProduct("User_Sara");

        // للتأكد أنهما نفس الكائن في الذاكرة (Memory Reference Check)
        System.out.println("هل book1 و book2 هما نفس الكائن في الذاكرة؟ " + (book1 == book2));

        /* المخرجات المتوقعة:
           المستخدم User_Ahmed يتصفح الآن: Java Design Patterns للبائع: O'Reilly
           المستخدم User_Sara يتصفح الآن: Java Design Patterns للبائع: O'Reilly
           هل book1 و book2 هما نفس الكائن في الذاكرة؟ true
        */
    }
}
