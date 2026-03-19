package BTTH.command;

import BTTH.factorry.AirConditioner;
import BTTH.factorry.Device;

public class ChangeTemparatureCommand implements Command{
    private AirConditioner device;

    public Device getDevice() {
        return device;
    }

    public void setDevice(AirConditioner device) {
        this.device = device;
    }

    @Override
    public void excute() {

    }

    @Override
    public void undo() {

    }

    @Override
    public void redo() {

    }

    public void increment(){
        device.setTemp(device.getTemp() + 1);
    }

    public void decrement(){
        device.setTemp(device.getTemp() - 1);
    }
}
