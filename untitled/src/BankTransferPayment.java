public class BankTransferPayment implements IPayment {
    @Override
    public void processPayment(double amount) {
        System.out.println("Банковский перевод на сумму: " + amount);
    }
}
