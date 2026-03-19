package BTTH.facade;

import BTTH.factorry.AirConditioner;
import BTTH.factorry.Device;
import BTTH.factorry.Light;

import java.util.ArrayList;
import java.util.List;

public class SmartHomeFacade {
    private List<Device> devices = new ArrayList<>();

    public void addDevice(Device device) {
        devices.add(device);
    }

    public void sleepMode() {
        for (Device device : devices) {
            if (device instanceof Light) {
                device.turnOff();
            }
            if (device instanceof AirConditioner) {
                device.turnOn();
            }
        }
    }

    public void leaveHomeMode() {
        for (Device device : devices) {
            device.turnOff();
        }
    }
}
