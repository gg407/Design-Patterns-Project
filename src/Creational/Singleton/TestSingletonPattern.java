package Creational.Singleton;

public class TestSingletonPattern {
    public static void main(String[] args) {
        // سطر كود زي ده هيطلع Error في الـ Compile لأن الـ Constructor مقفول:
        // DatabaseConnection db = new DatabaseConnection();

        // الطريقة الصح لاستدعاء الـ Singleton:
        DatabaseConnection connection1 = DatabaseConnection.getInstance();
        DatabaseConnection connection2 = DatabaseConnection.getInstance();

        // عشان نتأكد إنهم نفس الكائن بالظبط في الذاكرة:
        if (connection1 == connection2) {
            System.out.println("الـ HashCode متطابق! دي نسخة واحدة فعلاً في الذاكرة.");
        }
    }
}
