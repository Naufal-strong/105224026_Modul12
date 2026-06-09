public class TransferBank implements Payable, Refundable {

    @Override
    public void pay(double amount) {
        System.out.println("Transfer Bank: Rp" + amount);
    }

    @Override
    public void refund(double amount) {
        System.out.println("Refund Transfer Bank: Rp" + amount);
    }
}