package XuatSac.XuatSac2.notification;

public class PrintReceipt implements NotificationService{
    @Override
    public void sendMessage(String message) {
        System.out.println("Gửi qua print receint : " + message);
    }
}