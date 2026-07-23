package Structural.Flyweight;

// البيانات الثابتة للمنتج المخزنة مرة واحدة (Flyweight)
class ProductCatalogItem {
    private String title;
    private String seller;
    public ProductCatalogItem(String title, String seller) {
        this.title = title;
        this.seller = seller;
    }
    public void viewProduct(String userId) {
        System.out.println("المستخدم " + userId + " يتصفح الآن: " + title + " للبائع: " + seller);
    }
}
