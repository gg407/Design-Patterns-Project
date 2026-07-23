package Behavioural.Visitor;

import java.util.ArrayList;
import java.util.List;

public class TestVisitorPattern {
    public static void main(String[] args) {
        List<Element> cartItems = new ArrayList<>();
        cartItems.add(new BookBook(200.0));       // كتاب بـ 200 جنيه
        cartItems.add(new Electronics(5000.0)); // شاشة بـ 5000 جنيه

        // خلق الزائر (حاسب الضرائب)
        Visitor taxCalculator = new TaxVisitor();

        System.out.println("--- جاري حساب الضرائب للمنتجات عبر الـ Visitor ---");
        for (Element item : cartItems) {
            item.accept(taxCalculator); // المنتج يستقبل الزائر، والزائر يقوم بالواجب
        }
    }
}
