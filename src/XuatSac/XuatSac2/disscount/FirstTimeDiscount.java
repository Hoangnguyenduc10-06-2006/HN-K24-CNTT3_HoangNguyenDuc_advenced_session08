package XuatSac.XuatSac2.disscount;

public class FirstTimeDiscount implements DiscountStrategy{
    @Override
    public double disscount(double amount) {
        double result = amount  * 0.015;
        return result;
    }
}
