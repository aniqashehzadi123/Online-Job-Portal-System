package model;

public class JobListing {

    private int id;
    private String title;
    private String description;
    private Employer employer;
    private String salaryRange;
    private String tags;

    public JobListing(int id, String title, String description,
                      Employer employer, String salaryRange, String tags) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.employer = employer;
        this.salaryRange = salaryRange;
        this.tags = tags;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getSalaryRange() { return salaryRange; }
}
