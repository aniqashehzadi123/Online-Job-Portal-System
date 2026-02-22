package model;

public class JobSeeker extends User {

    public JobSeeker(int id, String name, String email, String password,
                     String skills, String resume, String pref) {
        super(id, name, email, password);
    }
}
