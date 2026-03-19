package BTTH.adapter;

public class TemperatureAdapter implements TemperatureSensor{
    private OldThermometer old;

    public void TemperatureSensor(OldThermometer old){
        this.old = old;
    }

    @Override
    public double getTemperatureCelsius() {
        return old.getTemperatureFahrenheit() - 32 / 1.8 ;
    }
}
