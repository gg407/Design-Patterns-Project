package Structural.Proxy;

// الوكيل (الـ Cache Proxy)
class CachedProductProxy implements ProductDetails {
    private RealProductDetails realProduct;
    private int productId;

    public CachedProductProxy(int id) { this.productId = id; }

    public void display() {
        if (realProduct == null) {
            realProduct = new RealProductDetails(productId); // يتم التحميل مرة واحدة فقط
        } else {
            System.out.println("إرجاع البيانات من الكاش سرياً (Cache Hit) دون إرهاق السيرفر.");
        }
        realProduct.display();
    }
}