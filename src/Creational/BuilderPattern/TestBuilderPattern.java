package Creational.BuilderPattern;

public class TestBuilderPattern {
    public static void main(String[] args) {
        // بنبني السندوتش خطوة بخطوة باللي إحنا عايزينه بس
        Burger myCustomBurger = new Burger.Builder()
                .setBread("عيش شوفان")
                .setMeat("تشيكن برجر")
                .addCheese() // حطينا جبنة
                // مادتش أمر للصوصات؟ عادي، السيستم مش هيضرب وهيحط القيمة الافتراضية
                .build(); // السطر ده هو اللي بيفحص الداتا ويرجع كائن الـ Burger في الآخر

        System.out.println("تم تجهيز السندوتش المخصص بنجاح!");
    }
}
