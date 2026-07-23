package Structural.Facade;

public class testFacadePattern {
    public static void main(String[] args) {
        // بدلاً من مناداة المخازن، الدفع، والشحن خطوة خطوة، نستخدم الواجهة المبسطة
        AmazonCheckoutFacade amazonApp = new AmazonCheckoutFacade();

        // ضغطة زر واحدة من المستخدم لشراء المنتج رقم 505
        amazonApp.checkout(505);

        /* المخرجات المتوقعة:
           تم حجز المنتج من المخزن.
           تم سحب قيمة المنتج.
           تم إصدار بوليصة الشحن.
           تمت العملية! العميل يرى شاشة 'تم الشراء بنجاح' فقط.
        */
    }
}
