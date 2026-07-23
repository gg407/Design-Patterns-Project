package Behavioural.Visitor;

// واجهة الزائر الذي يضم العمليات الجديدة
interface Visitor {
    void visit(BookBook book);
    void visit(Electronics electronics);
}
