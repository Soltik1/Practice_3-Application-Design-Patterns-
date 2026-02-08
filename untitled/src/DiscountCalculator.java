import java.util.ArrayList;
import java.util.List;

public class DiscountCalculator {
    private List<Discount> discounts = new ArrayList<>();

    public void addDiscount(Discount discount) {
        discounts.add(discount);
    }

    public double calculate(double amount) {
        double result = amount;
        for (Discount discount : discounts) {
            result = discount.apply(result);
        }
        return result;
    }
}
