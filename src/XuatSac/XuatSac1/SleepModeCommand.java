package XuatSac.XuatSac1;
import Gioi.Gioi2.Fan;
import Gioi.Gioi2.Observer;
import Gioi.Gioi2.Subject;
import Kha.Kha2.Light;

import java.util.ArrayList;
import java.util.List;

public class SleepModeCommand implements Subject {
    private int temperature;
    List<Observer> list = new ArrayList<>();
    Light light = new Light();

    public int getTemperature() {
        return temperature;
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
    }

    @Override
    public void attach(Observer o) {
        list.add(o);
        System.out.println(o.getClass().getSimpleName() + " đã đăng kí");
    }

    @Override
    public void detach(Observer o) {
        list.remove(o);
        System.out.println(o.getClass().getSimpleName() + " đã hủy đăng kí");
    }
    @Override
    public void notifyObservers() {
        System.out.println("Cảm biến: Nhiệt độ = " + temperature);
        for (Observer o : list) {
            o.update(temperature);
        }
    }

    public void sleepMode(){
        light.turnOff();
        for (Observer o : list) {
            o.update(temperature);
        }
    }
}
