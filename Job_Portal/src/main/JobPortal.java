package main;

import dao.*;
import model.*;
import observer.NotificationSystem;
import java.util.*;

public class JobPortal {

    private static UserDAO userDAO = new UserDAO();
    private static JobDAO jobDAO = new JobDAO();
    private static ApplicationDAO applicationDAO = new ApplicationDAO();
    private static NotificationDAO notificationDAO = new NotificationDAO();

    private static NotificationSystem notificationSystem = new NotificationSystem();

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Delete Account");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter your name: ");
                String name = sc.nextLine();

                System.out.print("Enter your email: ");
                String email = sc.nextLine();

                System.out.print("Enter your password: ");
                String pass = sc.nextLine();

                System.out.print("Job Seeker (J) or Employer (E): ");
                String type = sc.nextLine();

                if (userDAO.emailExists(email)) {
                    System.out.println("Account already exists.");
                    continue;
                }

                User user;
                if (type.equalsIgnoreCase("J")) {
                    user = new JobSeeker(0, name, email, pass, "", "", "");
                    userDAO.saveUser(user, "JOBSEEKER");
                } else {
                    user = new Employer(0, name, email, pass, name, "");
                    userDAO.saveUser(user, "EMPLOYER");
                }

                notificationSystem.addObserver(user);
                System.out.println("Account created successfully!");
            }

            else if (choice == 2) {
                System.out.print("Enter email: ");
                String email = sc.nextLine();

                System.out.print("Enter password: ");
                String pass = sc.nextLine();

                User user = userDAO.login(email, pass);
                if (user == null) {
                    System.out.println("Invalid credentials.");
                    continue;
                }

                if (user instanceof Employer) {
                    employerMenu(sc, (Employer) user);
                } else {
                    jobSeekerMenu(sc, (JobSeeker) user);
                }
            }

            else if (choice == 3) {
                System.out.print("Enter email: ");
                String email = sc.nextLine();

                System.out.print("Enter password: ");
                String pass = sc.nextLine();

                if (userDAO.deleteUser(email, pass)) {
                    System.out.println("Account deleted.");
                } else {
                    System.out.println("Invalid details.");
                }
            }

            else {
                System.out.println("Exiting...");
                break;
            }
        }
    }

    // ================= EMPLOYER MENU =================
    private static void employerMenu(Scanner sc, Employer employer) throws Exception {

        while (true) {
            System.out.println("\n--- Employer Menu ---");
            System.out.println("1. Post Job");
            System.out.println("2. View Applications");
            System.out.println("3. View All Jobs");
            System.out.println("4. Search Jobs");
            System.out.println("5. View Notifications");
            System.out.println("6. Logout");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Job title: ");
                    String title = sc.nextLine();

                    System.out.print("Description: ");
                    String desc = sc.nextLine();

                    System.out.print("Salary: ");
                    String salary = sc.nextLine();

                    System.out.print("Tags: ");
                    String tags = sc.nextLine();

                    jobDAO.postJob(title, desc, employer.getName(), salary, tags);
                    System.out.println("Job posted.");
                    break;

                case 2:
                    List<Map<String, String>> apps = applicationDAO.getAllApplications();

                    for (Map<String, String> app : apps) {
                        System.out.println(
                            "ID: " + app.get("id") +
                            " | Seeker: " + app.get("seeker") +
                            " | Job: " + app.get("job") +
                            " | Status: " + app.get("status")
                        );
                    }

                    System.out.print("Application ID (0 cancel): ");
                    int appId = sc.nextInt();
                    sc.nextLine();
                    if (appId == 0) break;

                    System.out.print("Accept (A) / Reject (R): ");
                    String action = sc.nextLine();

                    String status =
                        action.equalsIgnoreCase("A") ? "ACCEPTED" : "REJECTED";

                    if (applicationDAO.updateStatus(appId, status)) {

                        String seekerEmail =
                            applicationDAO.getSeekerEmailByApplicationId(appId);

                        String employerName =
                            applicationDAO.getEmployerNameByApplicationId(appId);

                        if (seekerEmail != null && employerName != null) {
                            notificationDAO.addNotification(
                                seekerEmail,
                                "Employer " + employerName +
                                " has " + status + " your application"
                            );
                        }

                        System.out.println("Application " + status);
                    }
                    break;

                case 3:
                    for (JobListing job : jobDAO.searchJobs("")) {
                        System.out.println(job.getId() + " | " + job.getTitle());
                    }
                    break;

                case 4:
                    System.out.print("Keyword: ");
                    String key = sc.nextLine();
                    for (JobListing job : jobDAO.searchJobs(key)) {
                        System.out.println(job.getId() + " | " + job.getTitle());
                    }
                    break;

                case 5:
                    for (String n : notificationDAO.getNotifications(employer.getEmail())) {
                        System.out.println(n);
                    }
                    break;

                case 6:
                    return;
            }
        }
    }

    // ================= JOB SEEKER MENU =================
    private static void jobSeekerMenu(Scanner sc, JobSeeker seeker) throws Exception {

        while (true) {
            System.out.println("\n--- Job Seeker Menu ---");
            System.out.println("1. View Jobs");
            System.out.println("2. Search Jobs");
            System.out.println("3. Apply Job");
            System.out.println("4. View Notifications");
            System.out.println("5. Logout");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    for (JobListing job : jobDAO.searchJobs("")) {
                        System.out.println(job.getId() + " | " + job.getTitle());
                    }
                    break;

                case 2:
                    System.out.print("Keyword: ");
                    String key = sc.nextLine();
                    for (JobListing job : jobDAO.searchJobs(key)) {
                        System.out.println(job.getId() + " | " + job.getTitle());
                    }
                    break;

                case 3:
                    System.out.print("Job ID: ");
                    int jobId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Job Title: ");
                    String jobTitle = sc.nextLine();

                    applicationDAO.applyForJob(
                        jobId, jobTitle,
                        seeker.getEmail(), seeker.getName()
                    );

                    String employerEmail =
                        jobDAO.getEmployerEmailByJobTitle(jobTitle);

                    if (employerEmail != null) {
                        notificationDAO.addNotification(
                            employerEmail,
                            "New application received for " + jobTitle
                        );
                    }

                    System.out.println("Application submitted.");
                    break;

                case 4:
                    List<String> notes =
                        notificationDAO.getNotifications(seeker.getEmail());

                    if (notes.isEmpty()) {
                        System.out.println("No notifications available.");
                    } else {
                        for (String n : notes) {
                            System.out.println(n);
                        }
                    }
                    break;

                case 5:
                    return;
            }
        }
    }
}
