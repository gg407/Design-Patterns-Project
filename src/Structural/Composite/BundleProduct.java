package Structural.Composite;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

// حزمة تحتوي على منتجات أو حزم أخرى (Composite)
class BundleProduct implements CatalogComponent {
    private List<CatalogComponent> subComponents = new ArrayList<>();

    public void add(CatalogComponent component) { subComponents.add(component); }

    public double calculatePrice() {
        double total = 0;
        for (CatalogComponent comp : subComponents) {
            total += comp.calculatePrice(); // تحسب السعر بشكل شجري تلقائياً
        }
        return total * 0.9; // خصم 10% لأنها حزمة
    }
}