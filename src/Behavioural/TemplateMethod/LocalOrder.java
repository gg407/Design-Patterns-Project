package Behavioural.TemplateMethod;

// تنفيذ الشحن المحلي
class LocalOrder extends OrderProcessTemplate {
    @Override
    protected void calculateShipping() {
        System.out.println("شحن محلي: تكلفة ثابتة 50 جنيهاً.");
    }
}