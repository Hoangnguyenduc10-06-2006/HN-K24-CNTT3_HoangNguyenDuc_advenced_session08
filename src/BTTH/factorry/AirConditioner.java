package BTTH.factorry;

public class AirConditioner implements Device{

    private int temp;

    public void setTemp(int temp) {
        this.temp = temp;
    }

    public int getTemp() {
        return temp;
    }

    @Override
    public void turnOn() {
        System.out.println("Điều hòa đã bật");
    }

    @Override
    public void turnOff() {
        System.out.println("Điều hòa đã tắt");
    }

    @Override
    public String getName() {
        return "";
    }


}
