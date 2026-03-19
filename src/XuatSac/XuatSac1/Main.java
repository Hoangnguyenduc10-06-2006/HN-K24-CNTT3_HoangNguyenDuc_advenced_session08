package XuatSac.XuatSac1;


import Kha.Kha2.Light;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        SleepModeCommand sleepModeCommand = new SleepModeCommand();

        Fan fan = new Fan();
       AirConditioner ar = new AirConditioner();

        sleepModeCommand.attach(ar);
        sleepModeCommand.attach(fan);

        sleepModeCommand.setTemperature(28);
       sleepModeCommand.sleepMode();


       sleepModeCommand.setTemperature(32);
       sleepModeCommand.notifyObservers();

    }
}
