package Kha.Kha2;

public class SmartHomeFacade {
    Light light = new Light();
    Fan fan = new Fan();
    AirConditioner airConditioner = new AirConditioner();
    TemperatureSensor temperatureSensor;

    public SmartHomeFacade(TemperatureSensor temperatureSensor) {
        this.temperatureSensor = temperatureSensor;
    }

    public void leaveHome(){
      light.turnOff();
      fan.turnOff();
      airConditioner.turnOff();
    }
    public void sleepMode(){
        light.turnOff();
        fan.speedLow();
        airConditioner.setTemperature(28);
    }
    public void getCurrentTemperature(){
        System.out.printf("Nhiệt độ hiện tại: %.1f°C%n", temperatureSensor.getTemperatureCelsius());
    }

}
