package Behavioural.Command;

// الـ Command الفعلي لتحديث السعر
class UpdatePriceCommand implements Command {
    private ProductService productService;
    private String productId;
    private double oldPrice;
    private double newPrice;

    public UpdatePriceCommand(ProductService service, String id, double oldP, double newP) {
        this.productService = service;
        this.productId = id;
        this.oldPrice = oldP;
        this.newPrice = newP;
    }

    @Override
    public void execute() {
        productService.updatePrice(productId, newPrice);
    }

    @Override
    public void undo() {
        productService.updatePrice(productId, oldPrice);
    }
}