package Structural.Proxy;

// الكائن الحقيقي المكلف
class RealProductDetails implements ProductDetails {
    private int productId;
    public RealProductDetails(int id) {
        this.productId = id;
        System.out.println("جلب بيانات المنتج والصور من الداتابيز (عملية ثقيلة)...");
    }
    public void display() {
        System.out.println("عرض تفاصيل المنتج رقم: " + productId);
    }
}