package Structural.Bridge;

public class testBridgePattern {
    public static void main(String[] args) {
        // إنشاء طرق شحن مختلفة
        ShippingMethod prime = new PrimeShipping();
        ShippingMethod regular = new RegularShipping();

        // ربط المنتج بطريقة الشحن ديناميكيًا (بدون دمجهم في فئة واحدة ثابته)
        Product iphoneWithPrime = new Electronics("iPhone 15", prime);
        Product laptopWithRegular = new Electronics("Dell Laptop", regular);

        iphoneWithPrime.processOrder();
        laptopWithRegular.processOrder();

        /* المخرجات المتوقعة:
           معالجة طلب جهاز إلكتروني: شحن سريع (Prime) لـ iPhone 15 خلال 24 ساعة.
           معالجة طلب جهاز إلكتروني: شحن عادي لـ Dell Laptop خلال 5 أيام.
        */
    }
}
