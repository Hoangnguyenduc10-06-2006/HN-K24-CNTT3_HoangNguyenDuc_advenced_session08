package BTTH.command;

import BTTH.factorry.Device;

public class TurnOffLightCommand implements Command {
    private Device device;

    public Device getDevice() {
        return device;
    }

    public void setDevice(Device device) {
        this.device = device;
    }

    @Override
    public void excute() {
        device.turnOn();
    }

    @Override
    public void undo() {
        device.turnOff();
    }

    @Override
    public void redo() {
        device.turnOff();
    }
}