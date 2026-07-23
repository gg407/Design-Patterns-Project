package Creational.BuilderPattern;

public class Burger {

    private String bread;
    private String meat;
    private boolean extraCheese;

    // الـ Constructor بياخد الـ Builder
    private Burger(Builder builder) {
        this.bread = builder.bread;
        this.meat = builder.meat;
        this.extraCheese = builder.extraCheese;
    }

    // الكلاس الباني الداخلي
    public static class Builder {
        private String bread;
        private String meat;
        private boolean extraCheese = false; // قيمة افتراضية

        public Builder setBread(String bread) { this.bread = bread; return this; }
        public Builder setMeat(String meat) { this.meat = meat; return this; }
        public Builder addCheese() { this.extraCheese = true; return this; }

        public Burger build() { return new Burger(this); }
    }
}

// طريقة الاستخدام برة:
// Burger burger = new Burger.Builder().setBread("أسمر").setMeat("لحم").addCheese().build();