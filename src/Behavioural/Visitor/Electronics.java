package Behavioural.Visitor;

class Electronics implements Element {
    private double price;
    public Electronics(double price) { this.price = price; }
    public double getPrice() { return price; }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this); // الزائر يزور الإلكترونيات
    }
}
