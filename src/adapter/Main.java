package adapter;

import adapter.processor.IPaymentProcessor;
import adapter.processor.PayPalPaymentProcessor;
import adapter.thirdparty.StripePaymentService;
import adapter.thirdparty.SquarePaymentService;
import adapter.adapters.StripePaymentAdapter;
import adapter.adapters.SquarePaymentAdapter;

public class Main {
    public static void main(String[] args) {
        IPaymentProcessor paypal = new PayPalPaymentProcessor();
        paypal.processPayment(99.99);

        StripePaymentService stripeService = new StripePaymentService();
        IPaymentProcessor stripe = new StripePaymentAdapter(stripeService);
        stripe.processPayment(149.99);

        SquarePaymentService squareService = new SquarePaymentService();
        IPaymentProcessor square = new SquarePaymentAdapter(squareService);
        square.processPayment(199.99);
    }
}