package Structural.Proxy;

public class testProxyPattern {
    public static void main(String[] args) {
        // ننشئ الوكيل للمنتج رقم 99 (لن يذهب للداتابيز فورًا)
        ProductDetails product = new CachedProductProxy(99);

        // أول مستخدم يطلب تفاصيل المنتج (سيذهب للداتابيز ويخزنها كاش)
        System.out.println("الطلب الأول للمنتج:");
        product.display();

        // مستخدم آخر يطلب نفس المنتج (سيرجع من الكاش مباشرة)
        System.out.println("\nالطلب الثاني لنفس المنتج:");
        product.display();

        /* المخرجات المتوقعة:
           الطلب الأول للمنتج:
           جلب بيانات المنتج والصور من الداتابيز (عملية ثقيلة)...
           عرض تفاصيل المنتج رقم: 99

           الطلب الثاني لنفس المنتج:
           إرجاع البيانات من الكاش سرياً (Cache Hit) دون إرهاق السيرفر.
           عرض تفاصيل المنتج رقم: 99
        */
    }
}
