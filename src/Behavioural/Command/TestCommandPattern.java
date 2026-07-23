package Behavioural.Command;

public class TestCommandPattern {
    public static void main(String[] args) {
        ProductService service = new ProductService();
        CommandInvoker invoker = new CommandInvoker();

        String productId = "PROD-77";
        double oldPrice = 100.0;
        double newPrice = 120.0;

        // التاجر قام بتعديل السعر
        Command updatePrice = new UpdatePriceCommand(service, productId, oldPrice, newPrice);
        System.out.println("--- التاجر يضغط على زر تحديث السعر ---");
        invoker.executeCommand(updatePrice);

        // التاجر اكتشف خطأ وضغط Ctrl+Z (Undo)
        System.out.println("\n--- التاجر يضغط على زر تراجع (Undo) ---");
        invoker.clickUndo();
    }
}
