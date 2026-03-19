package XuatSac.XuatSac2.factory;

import XuatSac.XuatSac2.disscount.DiscountStrategy;
import XuatSac.XuatSac2.disscount.MemberDiscount;
import XuatSac.XuatSac2.notification.NotificationService;
import XuatSac.XuatSac2.notification.PrintReceipt;
import XuatSac.XuatSac2.payment.CODPayment;
import XuatSac.XuatSac2.payment.PaymentMethod;

public class POSFactory implements SalesChannelFactory {

    @Override
    public DiscountStrategy createDiscount() {
        return new MemberDiscount();
    }

    @Override
    public PaymentMethod createPayment() {
        return new CODPayment();
    }

    @Override
    public NotificationService createNotification() {
        return new PrintReceipt();
    }
}
