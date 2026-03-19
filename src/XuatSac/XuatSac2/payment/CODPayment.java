package XuatSac.XuatSac2.payment;

public class CODPayment implements PaymentMethod{
    @Override
    public void payment(double amount) {
        System.out.println("Thanh toán qua COD : " + amount);
    }
}
