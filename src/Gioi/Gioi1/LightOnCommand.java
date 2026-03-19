package Gioi.Gioi1;

import Kha.Kha2.Light;

public class LightOnCommand implements Command{
    Light light = new Light();
    @Override
    public void execute() {
        light.turnOn();
    }

    @Override
    public void undo() {
        light.turnOff();
    }
}
