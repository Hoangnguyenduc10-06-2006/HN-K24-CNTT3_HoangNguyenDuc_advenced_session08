package XuatSac.XuatSac2.factory;

import XuatSac.XuatSac2.disscount.DiscountStrategy;
import XuatSac.XuatSac2.disscount.MemberDiscount;
import XuatSac.XuatSac2.notification.NotificationService;
import XuatSac.XuatSac2.notification.PushNotification;
import XuatSac.XuatSac2.payment.MomoPayment;
import XuatSac.XuatSac2.payment.PaymentMethod;

public class MobileAppFactory implements SalesChannelFactory {

    @Override
    public DiscountStrategy createDiscount() {
        return new MemberDiscount();
    }

    @Override
    public PaymentMethod createPayment() {
        return new MomoPayment();
    }

    @Override
    public NotificationService createNotification() {
        return new PushNotification();
    }
}