package Behavioural.Observer;

import java.util.ArrayList;
import java.util.List;

// المنتج المراد مراقبته
class ProductSubject {
    private List<NotificationObserver> observers = new ArrayList<>();
    private String name;
    private boolean inStock = false;

    public ProductSubject(String name) {
        this.name = name;
    }

    public void subscribe(NotificationObserver observer) {
        observers.add(observer);
    }

    public void unsubscribe(NotificationObserver observer) {
        observers.remove(observer);
    }

    public void setInStock(boolean inStock) {
        this.inStock = inStock;
        if (inStock) {
            notifyAllObservers();
        }
    }

    private void notifyAllObservers() {
        for (NotificationObserver observer : observers) {
            observer.update(name);
        }
    }
}
