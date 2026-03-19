package Gioi.Gioi2;

import java.util.ArrayList;
import java.util.List;

public class TemperatureSensor implements  Subject{
    int currentTempperature = 20;
    List<Observer> observers = new ArrayList<>();

    public int getCurrentTempperature() {
        return currentTempperature;
    }

    public void setCurrentTempperature(int currentTempperature) {
        this.currentTempperature = currentTempperature;
        notifyObservers();
    }

    @Override
    public void attach(Observer o) {
        observers.add(o);
        System.out.println(o.getClass().getSimpleName() + " đã đăng kí");
    }

    @Override
    public void detach(Observer o) {
        observers.remove(o);
        System.out.println(o.getClass().getSimpleName() + " đã hủy đăng kí");
    }
    @Override
    public void notifyObservers(){
        System.out.println("Cảm biến: Nhiệt độ = " + currentTempperature);
        for (Observer o : observers) {
            o.update(currentTempperature);
        }
    }
}
