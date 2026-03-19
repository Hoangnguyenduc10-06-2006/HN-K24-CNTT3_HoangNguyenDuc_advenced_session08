package XuatSac.XuatSac2.factory;

import XuatSac.XuatSac2.disscount.DiscountStrategy;
import XuatSac.XuatSac2.disscount.KioskDiscount;
import XuatSac.XuatSac2.notification.KioskNotification;
import XuatSac.XuatSac2.notification.NotificationService;
import XuatSac.XuatSac2.payment.KioskPayment;
import XuatSac.XuatSac2.payment.PaymentMethod;

public class KioskFactory implements SalesChannelFactory {

    @Override
    public DiscountStrategy createDiscount() {
        return new KioskDiscount();
    }

    @Override
    public PaymentMethod createPayment() {
        return new KioskPayment();
    }

    @Override
    public NotificationService createNotification() {
        return new KioskNotification();
    }
}