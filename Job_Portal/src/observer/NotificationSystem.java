package observer;

import java.util.*;
import model.Notification;

public class NotificationSystem {

    private List<Observer> observers = new ArrayList<>();

    public void addObserver(Observer o) {
        observers.add(o);
    }

    public void notifyObservers(Notification n) {
        for (Observer o : observers) {
            o.update(n);
        }
    }
}
