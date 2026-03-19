package XuatSac.XuatSac2.payment;

public class KioskPayment implements PaymentMethod {

    @Override
    public void payment(double amount) {
        System.out.println("Thanh toán tại Kiosk: " + amount);
    }
}