public class FixedDiscount implements Discount {
    private double value;

    public FixedDiscount(double value) {
        this.value = value;
    }

    @Override
    public double apply(double amount) {
        return amount - value;
    }
}
