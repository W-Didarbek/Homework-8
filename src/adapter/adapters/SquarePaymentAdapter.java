package adapter.adapters;

import adapter.processor.IPaymentProcessor;
import adapter.thirdparty.SquarePaymentService;

public class SquarePaymentAdapter implements IPaymentProcessor {
    private SquarePaymentService squareService;

    public SquarePaymentAdapter(SquarePaymentService squareService) {
        this.squareService = squareService;
    }

    public void processPayment(double amount) {
        squareService.charge(amount, "USD");
    }
}