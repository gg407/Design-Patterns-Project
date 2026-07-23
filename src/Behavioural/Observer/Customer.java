package Behavioural.Observer;

// العميل الفعلي المهتم بالمنتج
class Customer implements NotificationObserver {
    private String name;

    public Customer(String name) {
        this.name = name;
    }

    @Override
    public void update(String productName) {
        System.out.println("إشعار لـ " + name + ": المنتج [" + productName + "] متوفر الآن في المخازن، يمكنك الشراء!");
    }
}
