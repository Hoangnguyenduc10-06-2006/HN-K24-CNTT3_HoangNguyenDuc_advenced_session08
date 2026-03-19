package XuatSac.XuatSac2.disscount;

public class KioskDiscount implements DiscountStrategy {
    @Override
    public double disscount(double amount) {
        System.out.println("Giảm giá Kiosk 5%");
        return amount * 0.95;
    }

}