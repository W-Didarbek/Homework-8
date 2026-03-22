package decorator;

import decorator.beverage.*;
import decorator.decorator.*;

public class Main {
    public static void main(String[] args) {
        Beverage espresso = new Espresso();
        espresso = new Milk(espresso);
        espresso = new Sugar(espresso);
        System.out.println(espresso.getDescription() + " $" + espresso.cost());

        Beverage tea = new Tea();
        tea = new Milk(tea);
        tea = new WhippedCream(tea);
        System.out.println(tea.getDescription() + " $" + tea.cost());

        Beverage latte = new Latte();
        latte = new Sugar(latte);
        latte = new WhippedCream(latte);
        System.out.println(latte.getDescription() + " $" + latte.cost());

        Beverage mocha = new Mocha();
        mocha = new Milk(mocha);
        mocha = new Sugar(mocha);
        mocha = new WhippedCream(mocha);
        System.out.println(mocha.getDescription() + " $" + mocha.cost());
    }
}