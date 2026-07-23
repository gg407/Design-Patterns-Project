package Behavioural.Iterator;

public class TestIteratorPattern {
    public static void main(String[] args) {
        ProductList myCart = new ProductList();
        myCart.addProduct("سماعات لاسلكية");
        myCart.addProduct("شاحن سريع");
        myCart.addProduct("ماوس قيمنق");

        // خلق المكرر
        Iterator iterator = myCart.createIterator();

        System.out.println("--- جاري طباعة منتجات السلة دون معرفة هيكلها الداخلي ---");
        while (iterator.hasNext()) {
            String productName = (String) iterator.next();
            System.out.println("المنتج: " + productName);
        }
    }
}
