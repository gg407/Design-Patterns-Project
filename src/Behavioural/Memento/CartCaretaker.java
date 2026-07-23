package Behavioural.Memento;

import java.util.Stack;

class CartCaretaker {
    private Stack<CartMemento> history = new Stack<>();

    public void save(CartMemento memento) {
        history.push(memento);
    }

    public CartMemento undo() {
        if (!history.isEmpty()) {
            return history.pop();
        }
        return null;
    }
}
