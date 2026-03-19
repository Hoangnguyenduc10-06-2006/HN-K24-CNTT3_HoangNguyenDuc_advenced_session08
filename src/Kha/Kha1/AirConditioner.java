package Kha.Kha1;


public class AirConditioner implements Device {
    @Override
    public void turnOn() {
        System.out.println("Điều hòa đã bật");
    }

    @Override
    public void turnOff() {
        System.out.println("Đèn đã tắt");
    }

}
