package BTTH.factorry;

public class LightFactory extends FactoryDevice{

    @Override
    public Device createDevice() {
        return new Fan();
    }
}
