package Gioi.Gioi1;

import Kha.Kha2.Light;

public class LightOffCommand implements  Command{
   Light light = new Light();
    @Override
    public void execute() {
        light.turnOff();
    }

    @Override
    public void undo() {
        light.turnOn();
    }
}
