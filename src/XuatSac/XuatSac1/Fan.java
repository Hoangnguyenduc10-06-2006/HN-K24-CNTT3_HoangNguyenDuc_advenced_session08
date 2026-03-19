package XuatSac.XuatSac1;

import Gioi.Gioi2.Observer;

public class Fan implements Observer {
    @Override
    public void update(int temperature) {
        if (temperature <= 28 ) {
            System.out.println("Quạt:  Chạy tốc độ thấp");
        } else if (temperature <= 30) {
            System.out.println("Quạt: Nhiệt độ trung bình, chạy tốc độ vừa");
        } else {
            System.out.println("Quạt: Nhiệt độ cao, chạy tốc độ mạnh");
        }
    }
}
