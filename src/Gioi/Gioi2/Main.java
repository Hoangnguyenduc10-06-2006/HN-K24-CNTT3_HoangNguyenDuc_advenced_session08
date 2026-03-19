package Gioi.Gioi2;

public class Main {
    public static void main(String[] args) {
        TemperatureSensor sensor = new TemperatureSensor();
        Fan fan = new Fan();
        Humidifier humidifier = new Humidifier();

        sensor.attach(fan);
        sensor.attach(humidifier);

        sensor.setCurrentTempperature(18);
        sensor.setCurrentTempperature(26);

    }
}
