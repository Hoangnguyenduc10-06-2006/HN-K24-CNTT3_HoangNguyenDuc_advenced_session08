package BTTH.singleton;

public class HardwareConnection {
    private static HardwareConnection instance;

    private HardwareConnection() {
        System.out.println("Kết nối phần cứng được tạo!");
    }

    public static HardwareConnection getInstance() {
        if (instance == null) {
            instance = new HardwareConnection();
        }
        return instance;
    }



    public void conect() {
        System.out.println("Đã kết nối");
    }

    public void close() {
        System.out.println("Đã đóng kết nối");
    }


}

