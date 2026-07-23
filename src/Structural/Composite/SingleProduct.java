package Structural.Composite;

// منتج فردي (Leaf)
class SingleProduct implements CatalogComponent {
    private double price;
    public SingleProduct(double price) { this.price = price; }
    public double calculatePrice() { return price; }
}