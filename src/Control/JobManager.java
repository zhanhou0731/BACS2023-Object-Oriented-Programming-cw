package Control;

import ADT.ArrayList;
import ADT.SortedLinkedList;
import Utility.Validation;
import Entity.Jobs;
import Entity.Skill;
import java.util.Scanner;

public class JobManager {
    private final SortedLinkedList<Jobs> jobList;
    private int nextJobId = 1; // Track the next available ID
    Scanner scanner = new Scanner(System.in);
    
    public JobManager() {
        jobList = new SortedLinkedList<>(); 
    }
    
    // Helper method to generate a new job ID
    private String generateJobId() {
        return String.format("J%03d", nextJobId++);
    }
    
    // Method to update the nextJobId based on existing jobs
    public void updateNextJobId() {
        int maxId = 0;
        for (int i = 1; i <= jobList.getNumberOfEntries(); i++) {
            Jobs job = jobList.getEntry(i);
            String idStr = job.getJobId().substring(1); // Remove 'J' prefix
            try {
                int id = Integer.parseInt(idStr);
                if (id > maxId) {
                    maxId = id;
                }
            } catch (NumberFormatException e) {
                // Handle case where ID format is invalid
            }
        }
        nextJobId = maxId + 1;
    }
    
    public void addJob(Jobs job) {
        jobList.add(job);
        // Update the nextJobId if the added job has a higher ID
        String idStr = job.getJobId().substring(1);
        try {
            int id = Integer.parseInt(idStr);
            if (id >= nextJobId) {
                nextJobId = id + 1;
            }
        } catch (NumberFormatException e) {
            // Handle case where ID format is invalid
        }
    }
    
    public void AddJobViaInput() {
        String jobId = generateJobId(); // Automatically generate ID
        
        System.out.print("\nEnter job title: ");
        String title = scanner.nextLine();

        System.out.print("Enter company: ");
        String company = scanner.nextLine();

        System.out.print("Enter location: ");
        String location = scanner.nextLine();

        double salary = Validation.getValidInteger("Enter salary(RM): ");

        ArrayList<Skill> skills = new ArrayList<>();
        int skillCount = Validation.getValidInteger("Enter number of skills required: ");

        for (int i = 0; i < skillCount; i++) {
            System.out.println("\nEnter details for skill " + (i + 1) + ":");
            Skill newSkill = Skill.createSkillFromInput();
            skills.add(newSkill);
        }

        // Always set status to "Available"
        String status = "Available";
        Jobs newJob = new Jobs(jobId, title, company, location, salary, status);
        newJob.setSkillsRequired(skills);

        addJob(newJob);

        System.out.println("\nJob added successfully with ID: " + jobId);
    }

    public void removeJob(Jobs job) {
        jobList.remove(job);
    }
    
    public void removeJobViaInput() {
        if (jobList.isEmpty()) {
            System.out.println("No jobs to remove.");
            return;
        }

        displayJobs(); // Show jobs so the user can choose

        int choice = Validation.getValidInteger("Enter the number of the job to remove (1 - " + jobList.getNumberOfEntries() + "): ");

        if (choice >= 1 && choice <= jobList.getNumberOfEntries()) {
            Jobs jobToRemove = jobList.getEntry(choice);

            // Check if there are still applicants
            if (jobToRemove.getAppliedJobSeeker() != null && 
                jobToRemove.getAppliedJobSeeker().getNumberOfEntries() > 0) {
                System.out.println("Cannot remove job. There are still applicants who applied for this job.");
                return;
            }
            System.out.println(jobToRemove.getJobTitle() + " at " + jobToRemove.getCompany());
            System.out.print("Are you sure you want to remove this job? (Y/N):");
            String confirm = scanner.nextLine();

            if (confirm.equalsIgnoreCase("Y")) {
                removeJob(jobToRemove);
                System.out.println("Job removed successfully.");
            } else {
                System.out.println("Job removal cancelled.");
            }
        } else {
            System.out.println("Invalid choice. No job removed.");
        }
    }

    public void updateJobViaInput() {
        if (jobList.isEmpty()) {
            System.out.println("No jobs to update.");
            return;
        }

        displayJobs(); // Show current jobs

        int choice = Validation.getValidInteger("Enter the number of the job to update (1 - " + jobList.getNumberOfEntries() + "): ");

        if (choice >= 1 && choice <= jobList.getNumberOfEntries()) {
            Jobs jobToUpdate = jobList.getEntry(choice);

            System.out.println("\nUpdating Job: " + jobToUpdate.getJobTitle() + " at " + jobToUpdate.getCompany());

            System.out.print("Enter new job title (press Enter to keep '" + jobToUpdate.getJobTitle() + "'): ");
            String title = scanner.nextLine();
            if (!title.isEmpty()) jobToUpdate.setJobTitle(title);

            System.out.print("Enter new company (press Enter to keep '" + jobToUpdate.getCompany() + "'): ");
            String company = scanner.nextLine();
            if (!company.isEmpty()) jobToUpdate.setCompany(company);

            System.out.print("Enter new location (press Enter to keep '" + jobToUpdate.getLocation() + "'): ");
            String location = scanner.nextLine();
            if (!location.isEmpty()) jobToUpdate.setLocation(location);

            System.out.print("Enter new salary (or press Enter to keep '" + jobToUpdate.getSalary() + "'): ");
            String salaryInput = scanner.nextLine();
            if (!salaryInput.isEmpty()) {
                try {
                    double salary = Double.parseDouble(salaryInput);
                    jobToUpdate.setSalary(salary);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid salary input. Keeping old salary.");
                }
            }

            System.out.print("Enter new status (Available/Filled) (press Enter to keep '" + jobToUpdate.getStatus() + "'): ");
            String status = scanner.nextLine();
            if (!status.isEmpty()) jobToUpdate.setStatus(status);

            System.out.print("Do you want to update skills? (Y/N): ");
            String updateSkills = scanner.nextLine();
            if (updateSkills.equalsIgnoreCase("Y")) {
                ArrayList<Skill> newSkills = new ArrayList<>();
                int skillCount = Validation.getValidInteger("Enter number of new skills: ");
                scanner.nextLine(); // consume newline
                for (int i = 0; i < skillCount; i++) {
                   System.out.println("Enter details for skill " + (i + 1) + ":");
                Skill newSkill = Skill.createSkillFromInput();
                newSkills.add(newSkill);
                }
                jobToUpdate.setSkillsRequired(newSkills);
            }

            System.out.println("\nJob updated successfully!");
        } else {
            System.out.println("Invalid choice. No job updated.");
        }
    }
    
    public void searchJobs() {
    if (jobList.isEmpty()) {
        System.out.println("No jobs available to search.");
        return;
    }

    System.out.println("\nSearch by:");
    System.out.println("1. Job Title");
    System.out.println("2. Company");
    System.out.println("3. Location");
    System.out.println("4. Status");
    System.out.println("5. Salary Range");
    int choice = Validation.getValidInteger("Enter your choice: ");

    boolean found = false;
    String keyword = "";
    double minSalary = 0, maxSalary = 0;

    if (choice >= 1 && choice <= 4) {
        System.out.print("Enter keyword to search: ");
        keyword = scanner.nextLine().toLowerCase();
    } else if (choice == 5) {
        minSalary = Validation.getValidInteger("Enter minimum salary(RM): ");
        maxSalary = Validation.getValidInteger("Enter maximum salary(RM): ");
    } else {
        System.out.println("Invalid choice.");
        return;
    }
    
    System.out.println("\nSEARCH RESULTS");
    
    int resultCount = 0;
    for (int i = 1; i <= jobList.getNumberOfEntries(); i++) {
        Jobs job = jobList.getEntry(i);
        boolean match = false;

        switch (choice) {
            case 1:
                match = job.getJobTitle().toLowerCase().contains(keyword);
                break;
            case 2:
                match = job.getCompany().toLowerCase().contains(keyword);
                break;
            case 3:
                match = job.getLocation().toLowerCase().contains(keyword);
                break;
            case 4:
                match = job.getStatus().toLowerCase().contains(keyword);
                break;
            case 5:
                match = job.getSalary() >= minSalary && job.getSalary() <= maxSalary;
                break;
        }

        if (match) {
            found = true;
            resultCount++;
            displaySearchJobs(job,i);
            System.out.println();
        }
    }

    if (!found) {
        System.out.println("No jobs found matching your search.");
    } else {
        System.out.println("Found " + resultCount + " matching job(s)");
    }
}

    public Jobs getJob(int position) {
        if (position >= 1 && position <= jobList.getNumberOfEntries()) {
            return jobList.getEntry(position);
        } else {
            System.out.println("Invalid position.");
            return null;
        }
    }
    
    public void displayJobs() {
        boolean showApplicants = true;
        displayJobsInternal(showApplicants);
        }
    
    public void displaySearchJobs(Jobs job, int i){
        String headerFormat = "%-3s | %-8s | %-25s | %-20s | %-15s | %-10s | %-10s%n";
        String jobFormat = "%-3d | %-8s | %-25s | %-20s | %-15s | %-10.2f | %-10s%n";
        String divider = "-----------------------------------------------------------------------------------------------------------------";
        
        System.out.println(divider);
                System.out.printf(headerFormat, "No", "Job ID", "Job Title", "Company", "Location", "Salary(RM)", "Status");
                System.out.println(divider);

                System.out.printf(jobFormat,
                        i,
                        truncate(job.getJobId(), 8),
                        truncate(job.getJobTitle(), 25),
                        truncate(job.getCompany(), 20),
                        truncate(job.getLocation(), 15),
                        job.getSalary(),
                        job.getStatus());
                System.out.println(divider);

                System.out.println("   Skills Required:");
                job.displaySkillsRequired();
                System.out.println("   Applicants:");
                job.displayAppliedJobSeekers();
    }
    

    public void displayJobsWithoutApplicant() {
        boolean showApplicants = false;
        displayJobsInternal(showApplicants);
    }

    // Private helper method used by both
    private void displayJobsInternal(boolean showApplicants) {
        if (jobList.isEmpty()) {
            System.out.println("No jobs available.");
        } else {
            String headerFormat = "%-3s | %-8s | %-25s | %-20s | %-15s | %-10s | %-10s%n";
            String jobFormat = "%-3d | %-8s | %-25s | %-20s | %-15s | %-10.2f | %-10s%n";
            String divider = "------"
                    + "-----------------------------------------------------------------------------------------------------------";

            System.out.println("\nLIST OF ALL JOBS");

            for (int i = 1; i <= jobList.getNumberOfEntries(); i++) {
                Jobs job = jobList.getEntry(i);

                System.out.println("\nJob #" + i);
                System.out.println(divider);
                System.out.printf(headerFormat, "No", "Job ID", "Job Title", "Company", "Location", "Salary(RM)", "Status");
                System.out.println(divider);

                System.out.printf(jobFormat,
                        i,
                        truncate(job.getJobId(), 8),
                        truncate(job.getJobTitle(), 25),
                        truncate(job.getCompany(), 20),
                        truncate(job.getLocation(), 15),
                        job.getSalary(),
                        job.getStatus());
                System.out.println(divider);

                System.out.println("   Skills Required:");
                job.displaySkillsRequired();

                if (showApplicants) {
                    System.out.println("   Applicants:");
                    job.displayAppliedJobSeekers();
                }
            }
        }
    }

    public boolean isEmpty(){
        return jobList.isEmpty();
    }
    
    public SortedLinkedList<Jobs> getAllJobs() {
    return jobList;
    }
    
    public void generateLocationSortedReport() {
        if (jobList.isEmpty()) {
            System.out.println("No jobs available for report.");
            return;
        }

        System.out.println("\nGenerate Job Report:");
        System.out.println("1. Sort by Location");
        System.out.println("2. List All Available Jobs");
        System.out.println("3. List All Not Available Jobs");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // consume newline

        // Create a temporary list based on selection
        ArrayList<Jobs> tempList = new ArrayList<>();
        for (int i = 1; i <= jobList.getNumberOfEntries(); i++) {
            Jobs job = jobList.getEntry(i);
            switch (choice) {
                case 1: // All jobs for sorting
                    tempList.add(job);
                    break;
                case 2: // Only available jobs
                    if (job.getStatus().equalsIgnoreCase("Available")) {
                        tempList.add(job);
                    }
                    break;
                case 3: // Only not available jobs
                    if (!job.getStatus().equalsIgnoreCase("Available")) {
                        tempList.add(job);
                    }
                    break;
                default:
                    System.out.println("Invalid choice.");
                    return;
            }
        }

        if (tempList.isEmpty()) {
            System.out.println("No jobs matched your criteria.");
            return;
        }

        // Sort by location if that option was selected
        if (choice == 1) {
            for (int i = 0; i < tempList.getNumberOfEntries() - 1; i++) {
                for (int j = 0; j < tempList.getNumberOfEntries() - i - 1; j++) {
                    if (tempList.getEntry(j + 1).getLocation().compareToIgnoreCase(
                        tempList.getEntry(j + 2).getLocation()) > 0) {
                        Jobs temp = tempList.getEntry(j + 1);
                        tempList.replace(j + 1, tempList.getEntry(j + 2));
                        tempList.replace(j + 2, temp);
                    }
                }
            }
        }

        // Determine maximum widths for each column
        int maxTitleWidth = "Job Title".length();
        int maxCompanyWidth = "Company".length();
        int maxLocationWidth = "Location".length();
        int maxSalaryWidth = "Salary".length();
        int maxStatusWidth = "Status".length();

        for (int i = 1; i <= tempList.getNumberOfEntries(); i++) {
            Jobs job = tempList.getEntry(i);
            maxTitleWidth = Math.max(maxTitleWidth, Math.min(job.getJobTitle().length(), 30));
            maxCompanyWidth = Math.max(maxCompanyWidth, Math.min(job.getCompany().length(), 30));
            maxLocationWidth = Math.max(maxLocationWidth, Math.min(job.getLocation().length(), 30));
            maxSalaryWidth = Math.max(maxSalaryWidth, String.format("%.2f", job.getSalary()).length());
            maxStatusWidth = Math.max(maxStatusWidth, job.getStatus().length());
        }

        // Add padding (2 spaces on each side)
        maxTitleWidth += 4;
        maxCompanyWidth += 4;
        maxLocationWidth += 4;
        maxSalaryWidth += 4;
        maxStatusWidth += 4;

        // Build the format string dynamically
        String formatString = "| %-" + (maxTitleWidth) + "s " +
                             "| %-" + (maxCompanyWidth) + "s " +
                             "| %-" + (maxLocationWidth) + "s " +
                             "| %" + (maxSalaryWidth) + "s " +
                             "| %-" + (maxStatusWidth) + "s |\n";

        // Print the report header based on selection
        String reportTitle = switch (choice) {
            case 1 -> "JOB REPORT SORTED BY LOCATION";
            case 2 -> "AVAILABLE JOBS REPORT";
            case 3 -> "NOT AVAILABLE JOBS REPORT";
            default -> "JOB REPORT";
        };
        System.out.println("\n" + reportTitle);

        // Print top border
        printHorizontalBorder(maxTitleWidth, maxCompanyWidth, maxLocationWidth, maxSalaryWidth, maxStatusWidth);

        // Print header row
        System.out.printf(formatString, 
                truncate("Job Title", maxTitleWidth-4),
                truncate("Company", maxCompanyWidth-4),
                truncate("Location", maxLocationWidth-4),
                "Salary (RM)",
                "Status");

        // Print border under header
        printHorizontalBorder(maxTitleWidth, maxCompanyWidth, maxLocationWidth, maxSalaryWidth, maxStatusWidth);

        // Print each job in table format
        for (int i = 1; i <= tempList.getNumberOfEntries(); i++) {
            Jobs job = tempList.getEntry(i);
            System.out.printf(formatString,
                    truncate(job.getJobTitle(), maxTitleWidth-4),
                    truncate(job.getCompany(), maxCompanyWidth-4),
                    truncate(job.getLocation(), maxLocationWidth-4),
                    String.format("%.2f", job.getSalary()),
                    job.getStatus());
        }

        // Print bottom border
        printHorizontalBorder(maxTitleWidth, maxCompanyWidth, maxLocationWidth, maxSalaryWidth, maxStatusWidth);

        System.out.println("\nTotal jobs: " + tempList.getNumberOfEntries());
    }

    private void printHorizontalBorder(int titleWidth, int companyWidth, int locationWidth, int salaryWidth, int statusWidth) {
        System.out.print("+");
        printDashes(titleWidth + 2);
        System.out.print("+");
        printDashes(companyWidth + 2);
        System.out.print("+");
        printDashes(locationWidth + 2);
        System.out.print("+");
        printDashes(salaryWidth + 2);
        System.out.print("+");
        printDashes(statusWidth + 2);
        System.out.println("+");
    }

    private void printDashes(int length) {
        for (int i = 0; i < length; i++) {
            System.out.print("-");
        }
    }

    private String truncate(String str, int maxLength) {
        if (str.length() <= maxLength) {
            return str;
        }
        return str.substring(0, maxLength - 3) + "...";
    }

}
