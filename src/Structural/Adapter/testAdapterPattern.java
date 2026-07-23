package Structural.Adapter;

public class testAdapterPattern {
    public static void main(String[] args) {

        PayPalSDK payPalSDK = new PayPalSDK();
        PayPalAdapter payPalAdapter = new PayPalAdapter(payPalSDK);
        payPalAdapter.makePayment(10_000.0);

    }
}
