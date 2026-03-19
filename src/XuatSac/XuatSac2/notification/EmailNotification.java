package XuatSac.XuatSac2.notification;

public class EmailNotification implements NotificationService{
    @Override
    public void sendMessage(String message) {
        System.out.println("Gửi qua Email : " + message);
    }
}
