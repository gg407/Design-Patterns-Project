package Structural.Composite;

/*
 المشكلة في أمازون: نظام عربة التسوق وتجميع المنتجات.
  يمكنك شراء "منتج منفرد" (مثل شاحن)،
  أو شراء "حزمة عرض (Bundle)" تحتوي على (هاتف + شاحن + سماعة) بخصم معين.
 السيستم يجب أن يحسب السعر الإجمالي لعربة التسوق بنفس الطريقة
 سواء كانت تحتوي على منتجات فردية أو حزم مركبة.
*/
public class testCompositePattern {
    public static void main(String[] args) {
        // منتجات فردية (Leaves)
        CatalogComponent charger = new SingleProduct(30.0);
        CatalogComponent cable = new SingleProduct(15.0);
        CatalogComponent caseCover = new SingleProduct(20.0);

        // عمل "حزمة عرض" (Bundle) وتجميع المنتجات داخلها (Composite)
        BundleProduct mobileAccessoriesBundle = new BundleProduct();
        mobileAccessoriesBundle.add(charger);
        mobileAccessoriesBundle.add(cable);
        mobileAccessoriesBundle.add(caseCover);

        // حساب السعر الإجمالي للمنتجات الفردية
        System.out.println("سعر الشاحن منفردًا: $" + charger.calculatePrice());

        // حساب سعر الحزمة كاملة (التي تطبق خصم الـ 10% داخليًا شجريًا)
        System.out.println("سعر حزمة الاكسسوارات كاملة بعد الخصم الشجري: $" + mobileAccessoriesBundle.calculatePrice());

        /* المخرجات المتوقعة:
           سعر الشاحن منفردًا: $30.0
           سعر حزمة الاكسسوارات كاملة بعد الخصم الشجري: $58.5
           (حيث المجموع الأصلي 65 وبخصم 10% يصبح 58.5)
        */
    }
    }

