package Behavioural.Visitor;

// تطبيق الزائر الفعلي لحساب الضرائب
class TaxVisitor implements Visitor {
    @Override
    public void visit(BookBook book) {
        // الكتب معفاة من الضرائب أو عليها ضريبة منخفضة
        double tax = book.getPrice() * 0.05;
        System.out.println("ضريبة الكتاب تساوي: " + tax);
    }

    @Override
    public void visit(Electronics electronics) {
        // الإلكترونيات عليها ضريبة رفاهية 14%
        double tax = electronics.getPrice() * 0.14;
        System.out.println("ضريبة الإلكترونيات تساوي: " + tax);
    }
}