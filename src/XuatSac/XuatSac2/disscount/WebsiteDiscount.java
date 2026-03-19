package XuatSac.XuatSac2.disscount;

public class WebsiteDiscount implements DiscountStrategy{
    @Override
    public double disscount(double amount) {
        double result = amount  * 0.01;
        return result;
    }
}