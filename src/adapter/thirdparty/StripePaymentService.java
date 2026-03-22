package adapter.thirdparty;

public class StripePaymentService {
    public void makeTransaction(double totalAmount) {
        System.out.println("Processing transaction of $" + totalAmount + " via Stripe");
    }
}