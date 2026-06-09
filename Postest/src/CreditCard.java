public class CreditCard implements Payable, Refundable {
    @Override
    public void pay(double amount) {
        System.out.println("Pembayaran Credit Card: Rp" + amount);
    }

    @Override
    public void refund(double amount) {
        System.out.println("Refund Credit Card: Rp" + amount);
    }
}