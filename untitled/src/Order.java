import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<Product> products = new ArrayList<>();
    private IPayment payment;
    private IDelivery delivery;
    private INotification notification;

    public Order(IPayment payment, IDelivery delivery, INotification notification) {
        this.payment = payment;
        this.delivery = delivery;
        this.notification = notification;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public double getTotalPrice() {
        double total = 0;
        for (Product product : products) {
            total += product.getTotalPrice();
        }
        return total;
    }

    public void checkout(double finalPrice) {
        payment.processPayment(finalPrice);
        delivery.deliverOrder(this);
        notification.sendNotification("Заказ успешно оформлен");
    }
}
