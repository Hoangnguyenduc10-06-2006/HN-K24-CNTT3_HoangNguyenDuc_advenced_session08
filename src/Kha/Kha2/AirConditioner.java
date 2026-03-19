package Kha.Kha2;


public class AirConditioner implements Device {
    @Override
    public void turnOn() {
        System.out.println("Điều hòa đã bật");
    }

    @Override
    public void turnOff() {
        System.out.println("điều hòa đã tắt");
    }

    public void setTemperature(int temp) { System.out.println("FACADE: Điều hòa set " + temp + "°C"); }


}
