package XuatSac.XuatSac2.factory;

import XuatSac.XuatSac2.disscount.DiscountStrategy;
import XuatSac.XuatSac2.notification.NotificationService;
import XuatSac.XuatSac2.payment.PaymentMethod;

public interface SalesChannelFactory {
    public DiscountStrategy createDiscount() ;
    public PaymentMethod createPayment();
    public NotificationService createNotification() ;
}
