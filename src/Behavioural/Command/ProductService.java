package Behavioural.Command;

// الـ Receiver: الكائن الفعلي الذي يحتوي البزنس لوجيك
class ProductService {
    public void updatePrice(String id, double price) {
        System.out.println("تم تحديث سعر المنتج " + id + " إلى " + price);
    }
}