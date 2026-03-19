package BTTH.factorry;

public class Light implements Device {
    @Override
    public void turnOn() {
        System.out.println("Đèn đã bật");
    }

    @Override
    public void turnOff() {
        System.out.println("Đèn đã tắt");
    }

    @Override
    public String getName() {
        return "";
    }
}
