package Creational.Singleton;

public class DatabaseConnection {
    // 1. بنعمل نسخة static من الكلاس نفسه
    private static DatabaseConnection instance;

    // 2. الـ Constructor لازم يكون private عشان نمنع الـ new من برة
    private DatabaseConnection() {
        System.out.println("تم إنشاء الاتصال بالقاعدة لأول مرة والوحيدة!");
    }

    // 3. دالة static هي الطريقة الوحيدة للحصول على النسخة
    public static DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection(); // بيعمل الـ new هنا أول مرة بس
        }
        return instance; // بيرجع نفس النسخة كل مرة بعد كده
    }
}