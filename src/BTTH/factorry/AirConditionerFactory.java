package BTTH.factorry;

public class AirConditionerFactory extends FactoryDevice{
    @Override
    public Device createDevice() {
        return new AirConditioner();
    }
}
