public class GiftVoucher implements Payable {

    @Override
    public void pay(double amount) {
        System.out.println("Pembayaran dengan Gift Voucher: Rp" + amount);
    }
}