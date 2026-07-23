package Behavioural.Visitor;

class BookBook implements Element {
    private double price;
    public BookBook(double price) { this.price = price; }
    public double getPrice() { return price; }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this); // الزائر يزور الكتاب
    }
}
