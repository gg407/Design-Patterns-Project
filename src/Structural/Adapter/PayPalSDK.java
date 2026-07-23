package Structural.Adapter;

class PayPalSDK {
    public void sendPaymentInUSD(double usdAmount) {
        System.out.println("تم الدفع عبر PayPal بمبلغ: $" + usdAmount);
    }
}
