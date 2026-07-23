package Structural.Flyweight;

import java.util.HashMap;
import java.util.Map;

// مصنع لمنع تكرار البيانات في الذاكرة
class AmazonCatalog {
    private static Map<String, ProductCatalogItem> items = new HashMap<>();

    public static ProductCatalogItem getItem(String title, String seller) {
        if (!items.containsKey(title)) {
            items.put(title, new ProductCatalogItem(title, seller));
        }
        return items.get(title);
    }
}