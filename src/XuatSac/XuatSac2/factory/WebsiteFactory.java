package XuatSac.XuatSac2.factory;

import XuatSac.XuatSac2.disscount.DiscountStrategy;
import XuatSac.XuatSac2.disscount.WebsiteDiscount;
import XuatSac.XuatSac2.notification.EmailNotification;
import XuatSac.XuatSac2.notification.NotificationService;
import XuatSac.XuatSac2.payment.CreditCardPayment;
import XuatSac.XuatSac2.payment.PaymentMethod;

public class WebsiteFactory implements SalesChannelFactory {

    @Override
    public DiscountStrategy createDiscount() {
        return new WebsiteDiscount();
    }

    @Override
    public PaymentMethod createPayment() {
        return new CreditCardPayment();
    }

    @Override
    public NotificationService createNotification() {
        return new EmailNotification();
    }
}