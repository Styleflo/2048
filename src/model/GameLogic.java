package model;

import java.util.ArrayList;

public class GameLogic {
    private ArrayList<Observer> obs = new ArrayList<>(10);

    public GameLogic() {}

    public void addObserver(Observer o) {
        this.obs.add(o);
    }

    public void removeObserver(Observer o) {
        this.obs.remove(o);
    }

    public void notifyObservers() {
        for (Observer o : obs) {
            o.update();
        }
    }
}
