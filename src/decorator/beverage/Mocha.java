package decorator.beverage;

public class Mocha implements Beverage {
    public String getDescription() {
        return "Mocha";
    }

    public double cost() {
        return 2.79;
    }
}