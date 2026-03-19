package Gioi.Gioi1;

public class ACSetTemperatureCommand implements Command {
    AirConditioner airConditioner;
    private int newTemp;
    private int prevTemp;

    public ACSetTemperatureCommand(AirConditioner airConditioner, int newTemp, int prevTemp) {
        this.airConditioner = airConditioner;
        this.newTemp = newTemp;
        this.prevTemp = prevTemp;
    }


    @Override
    public void execute() {
        prevTemp = airConditioner.getTemperature();
        airConditioner.setTemperature(newTemp);
    }

    @Override
    public void undo() {
        airConditioner.setTemperature(prevTemp);
    }
}
