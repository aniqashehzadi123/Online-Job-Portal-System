package model;

public class Employer extends User {

    private String companyName;
    private String branding;

    public Employer(int id, String name, String email, String password,
                    String companyName, String branding) {
        super(id, name, email, password);
        this.companyName = companyName;
        this.branding = branding;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void createJobListing(JobListing job) {
        System.out.println(companyName + " created job listing: " + job.getTitle());
    }
}
