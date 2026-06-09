public class OrderService {

    private Payable payment;
    private EmailNotif notifier;

    public OrderService(
            Payable payment,
            EmailNotif notifier) {

        this.payment = payment;
        this.notifier = notifier;
    }

    public void createOrder(double amount) {

        System.out.println("Menyimpan data pesanan...");

        payment.pay(amount);

        notifier.sendEmail(
                "Pesanan berhasil dibuat");
    }
}