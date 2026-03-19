package Kha.Kha1;


public class Fan implements Device {
    @Override
    public void turnOn() {
        System.out.println("quạt đã bật");
    }

    @Override
    public void turnOff() {
        System.out.println("quạt đã tắt");
    }

}

