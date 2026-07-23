package Behavioural.Iterator;

import java.util.ArrayList;
import java.util.List;

// الـ Collection الفعلي (قائمة المنتجات)
class ProductList implements ProductCollection {
    private List<String> products = new ArrayList<>();

    public void addProduct(String name) { products.add(name); }

    @Override
    public Iterator createIterator() {
        return new ProductIterator(products);
    }
}