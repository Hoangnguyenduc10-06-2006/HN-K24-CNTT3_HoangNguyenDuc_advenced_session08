package XuatSac.XuatSac2.notification;

public class PushNotification implements NotificationService{
    @Override
    public void sendMessage(String message) {
        System.out.println("Gửi qua push notification : " + message);
    }
}
