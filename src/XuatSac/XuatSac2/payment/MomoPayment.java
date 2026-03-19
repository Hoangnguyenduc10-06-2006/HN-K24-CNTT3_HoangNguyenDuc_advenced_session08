package XuatSac.XuatSac2.payment;

public class MomoPayment implements PaymentMethod{
    @Override
    public void payment(double amount) {
        System.out.println("Thanh toán qua Momo : " + amount);
    }
}