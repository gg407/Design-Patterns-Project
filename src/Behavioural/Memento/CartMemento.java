package Behavioural.Memento;

import java.util.Objects;

// التذكار: الكائن المخزن للحالة (immutable)
class CartMemento {
    private final String cartState; // يمكن أن تكون لستة من المنتجات في الواقع

    public CartMemento(String state) {
        this.cartState = state;
    }

    public String getState() { return cartState; }


}