package Kha.Kha2;

public class Main {
    public static void main(String[] args) {
        OldThermometer oldThermometer = new OldThermometer();
        TemperatureSensor adapter = new ThermometerAdapter(oldThermometer);
        SmartHomeFacade facade = new SmartHomeFacade(adapter);

        facade.getCurrentTemperature();

        facade.leaveHome();

        facade.sleepMode();

    }
}
