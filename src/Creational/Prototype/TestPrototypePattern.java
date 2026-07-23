package Creational.Prototype;

public class TestPrototypePattern {
    public static void main(String[] args) {
        // كائن أصلي أخد وقت ومجهود في إنشائه أو داتا جاية من برة
        Document originalDoc = new Document("هذا هو نص العقد الأساسي والشروط العامة...");

        // عايزين نعمل نسخة تانية نعدل عليها اسم العميل بس
        Document clonedDoc = originalDoc.clone();

        // التعديل على النسخة الجديدة مش هيأثر على الأصلية
        clonedDoc.content = originalDoc.content + " [تعديل: خاص بالعميل محمد]";

        System.out.println("الأصل: " + originalDoc.content);
        System.out.println("النسخة: " + clonedDoc.content);

    }
}
