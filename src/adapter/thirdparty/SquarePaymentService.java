package adapter.thirdparty;

public class SquarePaymentService {
    public void charge(double amount, String currency) {
        System.out.println("Charging $" + amount + " " + currency + " via Square");
    }
}