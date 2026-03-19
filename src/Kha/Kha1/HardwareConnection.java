package Kha.Kha1;

public class HardwareConnection {
    public static HardwareConnection instance;

    private HardwareConnection() {
        System.out.println("Kết nối phần cứng được tạo!");
    }

    public static HardwareConnection getInstance (){
        if (instance == null){
            instance = new HardwareConnection();
        }
        return instance;
    }


   public void connect(){
       System.out.println("Đã kết nối");
   }
   public void disconnect(){
       System.out.println("Đẫ ngắt kết nối");
   }
}
