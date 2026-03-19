package Kha.Kha2;

public class ThermometerAdapter implements TemperatureSensor{
   private OldThermometer old;
    public ThermometerAdapter(OldThermometer old) {
        this.old = old;
    }

    @Override
    public double getTemperatureCelsius() {
        return (old.getTemperatureFahrenheit() - 32) * 5 / 9;
    }
}
