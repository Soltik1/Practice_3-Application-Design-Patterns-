public class Main {
    public static void main(String[] args) {

        IPayment payment = new CreditCardPayment();
        IDelivery delivery = new CourierDelivery();
        INotification notification = new EmailNotification();

        Order order = new Order(payment, delivery, notification);

        order.addProduct(new Product("Телефон", 150000, 1));
        order.addProduct(new Product("Чехол", 5000, 2));

        double total = order.getTotalPrice();
        System.out.println("Сумма без скидки: " + total);

        DiscountCalculator discountCalculator = new DiscountCalculator();
        discountCalculator.addDiscount(new PercentageDiscount(10));
        discountCalculator.addDiscount(new FixedDiscount(5000));

        double finalPrice = discountCalculator.calculate(total);
        System.out.println("Сумма со скидкой: " + finalPrice);

        order.checkout(finalPrice);
    }
}
