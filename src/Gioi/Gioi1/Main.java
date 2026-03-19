package Gioi.Gioi1;

import Kha.Kha2.Fan;
import Kha.Kha2.Light;

public class Main {
    public static void main(String[] args) {
        AirConditioner ac = new AirConditioner();

        RemoteControl remote = new RemoteControl(4);

        remote.setCommand(1, new LightOnCommand());
        remote.pressButton(1);

        remote.setCommand(2, new LightOffCommand());
        remote.pressButton(2);
        remote.pressUndo();

        remote.setCommand(3, new ACSetTemperatureCommand(ac, 26, ac.getTemperature()));
        remote.pressButton(3);
        remote.pressUndo();
    }
}
