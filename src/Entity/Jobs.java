package Entity;

import ADT.ArrayList;

public class Jobs implements Comparable<Jobs> {
    private String jobId;
    private String jobTitle;
    private String company;
    private String location;
    private double salary;
    private String status; //Available / Filled
    private ArrayList<Skill> skillsRequired;
    private ArrayList<JobSeeker> appliedJobSeeker;

    public Jobs(String jobId, String jobTitle, String company, String location, double salary, String status) {
        this.jobId = jobId;
        this.jobTitle = jobTitle;
        this.company = company;
        this.location = location;
        this.salary = salary;
        this.skillsRequired = new ArrayList<>(); // Initialize the skills list
        this.appliedJobSeeker = new ArrayList<>(); // Initialize the job seekers list
        this.status = status;
    }
    
    public Jobs(String jobId, String jobTitle, String company, String location, double salary, String status, ArrayList<Skill> skillsRequired, ArrayList<JobSeeker> appliedJobSeeker) {
        this.jobId = jobId;
        this.jobTitle = jobTitle;
        this.company = company;
        this.location = location;
        this.salary = salary;
        this.skillsRequired = skillsRequired;
        this.appliedJobSeeker = appliedJobSeeker; 
        this.status = status;
    }
    
    // Copy constructor
    public Jobs(Jobs original) {
        this.jobId = original.jobId;
        this.jobTitle = original.jobTitle;
        this.company = original.company;
        this.location = original.location;
        this.salary = original.salary;
        this.status = original.status;

        // Deep copy of skillsRequired
        this.skillsRequired = new ArrayList<>();
        for (int i = 1; i <= original.skillsRequired.getNumberOfEntries(); i++) {
            this.skillsRequired.add(original.skillsRequired.getEntry(i));
        }

        // Do not copy appliedJobSeeker, since this is a separate copy for a single applicant
        this.appliedJobSeeker = new ArrayList<>();
    }

    public String getJobId() {
        return jobId;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public String getCompany() {
        return company;
    }

    public String getLocation() {
        return location;
    }

    public double getSalary() {
        return salary;
    }

    public ArrayList<Skill> getSkillsRequired() {
        return skillsRequired;
    }

    public ArrayList<JobSeeker> getAppliedJobSeeker() {
        return appliedJobSeeker;
    }

    public String getStatus() {
        return status;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setSkillsRequired(ArrayList<Skill> skillsRequired) {
        this.skillsRequired = skillsRequired;
    }

    public void setAppliedJobSeeker(ArrayList<JobSeeker> appliedJobSeeker) {
        this.appliedJobSeeker = appliedJobSeeker;
    }
    
    public void addSkill(Skill skill) {
        skillsRequired.add(skill);
    }
    
    public void addJobSeeker(JobSeeker jobSeeker) {
        appliedJobSeeker.add(jobSeeker);
        if (appliedJobSeeker.getNumberOfEntries() >= 5) {
            status = "Not Available";
        }
    }
    
    public void jobFilled(boolean condition){
        if(condition)
            status = "Filled";
        else
            status = "Available";
    }

    @Override
    public String toString() {
        return "Jobs{" + "jobTitle=" + jobTitle + ", company=" + company + ", location=" + location + ", salary=" + salary + ", status=" + status;
    }
    
    public void displaySkillsRequired() {
        for (int i = 0; i < skillsRequired.getNumberOfEntries(); i++) {
            System.out.println("\t\t" + (i + 1) + ". " + skillsRequired.getEntry(i+1));
        }
    }
    public void displayAppliedJobSeekers() {
        if (appliedJobSeeker.isEmpty()) {
            System.out.println("\t\tNo job seekers have applied for this job.");
        } else {
            for (int i = 0; i < appliedJobSeeker.getNumberOfEntries(); i++) {
                    System.out.println("\t\t" + (i + 1) + ". " + appliedJobSeeker.getEntry(i+1));
                }
        }
    }
    
     @Override
    public int compareTo(Jobs other) {
        return this.jobId.compareTo(other.jobId); // Sort by ID instead of title
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Jobs other = (Jobs) obj;
        return this.jobId.equals(other.jobId); // You can compare more fields if needed
    }
}
