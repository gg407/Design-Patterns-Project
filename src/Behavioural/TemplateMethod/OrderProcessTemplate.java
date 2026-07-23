package Behavioural.TemplateMethod;

// القالب العام لمعالجة الطلب
abstract class OrderProcessTemplate {

    // هذه الدالة تمثل القالب الثابت الذي يحدد الترتيب
    public final void processOrder() {
        packItems();
        calculateShipping();
        receiptPayment();
        sendNotification();
    }

    private void packItems() {
        System.out.println("تم تجميع المنتجات وتغليفها في المخزن.");
    }

    private void receiptPayment() {
        System.out.println("تم سحب المبلغ بنجاح عبر بوابة الدفع الإلكترونية.");
    }

    private void sendNotification() {
        System.out.println("تم إرسال بريد إلكتروني وتحديث حالة الطلب للمستخدم.");
    }

    // خطوة متغيرة تختلف حسب نوع الشحن
    protected abstract void calculateShipping();
}
