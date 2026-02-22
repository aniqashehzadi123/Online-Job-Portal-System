package model;

import java.util.*;
import observer.Observer;

public class User implements Observer {

    protected int id;
    protected String name;
    protected String email;
    protected String password;

    private List<Notification> notifications = new ArrayList<>();

    public User(int id, String name, String email, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }

    @Override
    public void update(Notification notification) {
        notifications.add(notification);
        System.out.println(name + " received notification: " + notification.getMessage());
    }
}
