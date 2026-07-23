package Structural.Adapter;

class PayPalAdapter implements PaymentProcessor {
    private PayPalSDK payPalSDK;

    public PayPalAdapter(PayPalSDK sdk) { this.payPalSDK = sdk; }

    @Override
    public void makePayment(double amountInEGP) {
        // تحويل العملة وتغيير اسم الدالة ليناسب السيستم لدينا
        double amountInUSD = amountInEGP / 50.0;
        payPalSDK.sendPaymentInUSD(amountInUSD);
    }
}