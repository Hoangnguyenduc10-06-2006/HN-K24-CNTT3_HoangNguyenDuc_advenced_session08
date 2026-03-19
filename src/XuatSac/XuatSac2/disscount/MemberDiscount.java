package XuatSac.XuatSac2.disscount;

public class MemberDiscount implements DiscountStrategy{
    @Override
    public double disscount(double amount) {
        double result = amount  * 0.005;
        return result;
    }
}