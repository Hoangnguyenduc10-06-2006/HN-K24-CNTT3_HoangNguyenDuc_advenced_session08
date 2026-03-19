package XuatSac.XuatSac2.payment;

public class CreditCardPayment implements PaymentMethod{
    @Override
    public void payment(double amount) {
        System.out.println("Thanh toán qua thẻ tín dụng : " + amount);
    }
}