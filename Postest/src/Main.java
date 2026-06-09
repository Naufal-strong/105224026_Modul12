public class Main {

    public static void main(String[] args) {

        Payable payment = new Ovo();
        EmailNotif notifier = new EmailSystem();

        OrderService orderService =
                new OrderService(
                        payment,
                        notifier);

        orderService.createOrder(500000);
    }
}