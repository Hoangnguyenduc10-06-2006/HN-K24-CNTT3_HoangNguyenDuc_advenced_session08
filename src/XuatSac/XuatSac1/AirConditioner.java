package XuatSac.XuatSac1;


import Gioi.Gioi2.Observer;

public class AirConditioner implements Observer {
    private int Oldtemperature = 28;
    @Override
    public void update(int temperature) {
        System.out.println("Điều hòa: Nhiệt độ = " + Oldtemperature);
    }

    public void setTemperatureAr(int temp) {
        this.Oldtemperature = temp;
        System.out.println("Điều hòa: Nhiệt độ = " + temp);
    }

}


