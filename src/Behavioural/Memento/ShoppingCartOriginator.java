package Behavioural.Memento;

// الكائن الأساسي (سلة المشتريات)
class ShoppingCartOriginator {
    private String state;

    public void setState(String state) {
        this.state = state;
        System.out.println("حالة السلة الحالية: " + state);
    }

    // حفظ الحالة في Memento
    public CartMemento saveToMemento() {
        return new CartMemento(state);
    }

    // استعادة الحالة من Memento
    public void restoreFromMemento(CartMemento memento) {
        this.state = memento.getState();
        System.out.println("تم استعادة السلة للحالة السابقة: " + state);
    }
}
