package Creational.FactoryMethod;

public class TestFactoryPattern {
    public static void main(String[] args) {
        // إحنا بنتعامل مع الواجهة الكبيرة PizzaStore
        // هنا حددنا إننا شغالين مع فرع القاهرة
        PizzaStore cairoStore = new CairoPizzaStore();

        // الـ main بتطلب الطلب وهي مغمضة وعينها على الـ Abstract Method
        cairoStore.orderPizza();

        // المخرج في الـ Console هيكون: "تجهيز بيتزا الفراخ..."
        // لأن فرع القاهرة جواه هو اللي عمل نيو لبيتزا الفراخ.
    }
}
