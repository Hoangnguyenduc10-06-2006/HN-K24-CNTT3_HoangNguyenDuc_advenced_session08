package XuatSac.XuatSac2.notification;

public class KioskNotification implements NotificationService {

    @Override
    public void sendMessage(String orderId) {
        System.out.println("In hóa đơn tại Kiosk cho đơn: " + orderId);
    }
}