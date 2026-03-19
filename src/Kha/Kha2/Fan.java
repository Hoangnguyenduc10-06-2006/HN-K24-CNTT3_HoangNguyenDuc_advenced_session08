package Kha.Kha2;

public class Fan implements Device {
    @Override
    public void turnOn() {
        System.out.println("quạt đã bật");
    }

    @Override
    public void turnOff() {
        System.out.println("quạt đã tắt");
    }
    public void speedLow() {
        System.out.println("quạt chạy chế độ thấp");
    }

}

