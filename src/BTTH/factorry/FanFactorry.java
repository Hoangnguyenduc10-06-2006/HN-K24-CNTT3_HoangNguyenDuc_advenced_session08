package BTTH.factorry;

public class FanFactorry extends FactoryDevice{
    @Override
    public Device createDevice() {
        return new Fan();
    }
}
