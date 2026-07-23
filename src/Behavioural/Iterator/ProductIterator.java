package Behavioural.Iterator;

import java.util.List;

// كائن المكرر الفعلي الخاص بالقائمة
class ProductIterator implements Iterator {
    private List<String> products;
    private int position = 0;

    public ProductIterator(List<String> products) {
        this.products = products;
    }

    @Override
    public boolean hasNext() {
        return position < products.size();
    }

    @Override
    public Object next() {
        String product = products.get(position);
        position++;
        return product;
    }
}
