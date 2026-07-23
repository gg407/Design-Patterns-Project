package Creational.Prototype;

// الكلاس بيورث Cloneable
public class Document implements Cloneable {
    public String content;

    public Document(String content) { this.content = content; }

    // الـ Override لدالة النسخ
    @Override
    public Document clone() {
        try {
            return (Document) super.clone(); // بتنسخ الكائن في الذاكرة فوراً
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }
}

// الاستخدام:
// Document doc1 = new Document("عقد قديم");
// Document doc2 = doc1.clone(); // تم النسخ بدون نداء الـ Constructor تاني
