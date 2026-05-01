@FunctionalInterface
interface DiscountCalculator {
    double calculate(double price);
}

public class DiscountDemo {
    public static void main(String[] args) {

        DiscountCalculator tenPercent = price -> price * 0.9;
        DiscountCalculator twentyFivePercent = price -> price * 0.75;

        double price = 100;

        System.out.println(tenPercent.calculate(price));
        System.out.println(twentyFivePercent.calculate(price));
    }
}