package Behavioural.Visitor;

// واجهة العنصر الأساسي في النظام
interface Element {
    void accept(Visitor visitor);
}