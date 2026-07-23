package Behavioural.TemplateMethod;

// تنفيذ الشحن الدولي
class InternationalOrder extends OrderProcessTemplate {
    @Override
    protected void calculateShipping() {
        System.out.println("شحن دولي: حساب التكلفة بناءً على الوزن والجمارك والدولة.");
    }
}