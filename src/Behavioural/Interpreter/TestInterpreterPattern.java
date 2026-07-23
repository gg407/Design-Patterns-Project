package Behavioural.Interpreter;

public class TestInterpreterPattern {
    public static void main(String[] args) {
        // تحديد الكلمات المراد البحث عنها
        Expression isElectronics = new TerminalExpression("Electronics");
        Expression isSony = new TerminalExpression("Sony");

        // دمجهم ببوابة AND (يجب توفر الكلمتين معاً)
        Expression advancedSearchQuery = new AndExpression(isElectronics, isSony);

        // محاكاة نصوص قادمة من فلتر البحث
        String context1 = "Category: Electronics, Brand: Sony, Price: 400";
        String context2 = "Category: Clothes, Brand: Sony";

        System.out.println("هل السياق الأول يطابق البحث؟ " +
                advancedSearchQuery.interpret(context1)); // true
        System.out.println("هل السياق الثاني يطابق البحث؟ " +
                advancedSearchQuery.interpret(context2)); // false (لأن مفيش Electronics)
    }
}
