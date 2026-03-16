package Control;

import ADT.ArrayList;
import Utility.Validation;
import Entity.JobSeeker;
import Entity.Jobs;
import Entity.Skill;
import java.util.Scanner;
/**
*
* @author Seow Zhan Hou
*/
public class JobSeekerManager {
    private final ArrayList<JobSeeker> jobSeekers;
    Scanner scanner = new Scanner(System.in);
    
    public JobSeekerManager() {
        jobSeekers = new ArrayList<>();
    }
    
    public void addPreviousJobSeeker(JobSeeker seeker) {
        jobSeekers.add(seeker);
    }
    
    public void addJobSeeker(JobSeeker seeker) {
        jobSeekers.add(seeker);
        System.out.println("Job seeker added successfully!");
    }
    
         
    public JobSeeker getJobSeeker(int givenPosition){
        return jobSeekers.getEntry(givenPosition);
    }

    public ArrayList<JobSeeker> getAllJobSeekers() {
         return jobSeekers;
    }

    
    public void displayAllJobSeekers() {
        if (jobSeekers.isEmpty()) {
            System.out.println("No job seekers available.");
            return;
        }

        // Format strings for consistent alignment
        String headerFormat = "%-5s | %-15s | %-20s | %-5s | %-15s | %-20s%n";
        String divider = "-------------------------------------------------------------------------------------------";
        String seekerFormat = "%-5d | %-15s | %-20s | %-5d | %-15s | %-20s%n";

        System.out.println("\nLIST OF ALL JOB SEEKERS");
        
        //print every jobSeeker in the list
        for (int i = 1; i <= jobSeekers.getNumberOfEntries(); i++) {
            JobSeeker seeker = jobSeekers.getEntry(i);
            System.out.println(divider);
            System.out.printf(headerFormat, 
                             "No.", 
                             "Student ID", 
                             "Name", 
                             "Age", 
                             "Location", 
                             "Desired Job");
            System.out.println(divider);

            // Print main seeker details
            System.out.printf(seekerFormat,
                             i,
                             truncate(seeker.getStudentID(), 15),
                             truncate(seeker.getName(), 20),
                             seeker.getAge(),
                             truncate(seeker.getLocation(), 15),
                             truncate(seeker.getDesiredJobType(), 20));
            System.out.println(divider);

            // Display skills with label
            System.out.println("   Skills:");
            seeker.displaySkills();

            // Display applied jobs with label
            System.out.println("   Applied Jobs:");
            seeker.displayJobsApplied();
            System.out.println();
        }
    }
    
    private void displayJobSeeker(JobSeeker seeker, int index) {
        String headerFormat = "%-5s | %-15s | %-20s | %-5s | %-15s | %-20s%n";
        String divider = "-------------------------------------------------------------------------------------------";
        String seekerFormat = "%-5d | %-15s | %-20s | %-5d | %-15s | %-20s%n";

        System.out.println(divider);
        System.out.printf(headerFormat, "No.", "Student ID", "Name", "Age", "Location", "Desired Job");
        System.out.println(divider);
        //print with nice format with the help of truncate
        System.out.printf(seekerFormat,
                index,
                truncate(seeker.getStudentID(), 15),
                truncate(seeker.getName(), 20),
                seeker.getAge(),
                truncate(seeker.getLocation(), 15),
                truncate(seeker.getDesiredJobType(), 20));
        System.out.println(divider);

        System.out.println("   Skills:");
        seeker.displaySkills();

        System.out.println("   Applied Jobs:");
        seeker.displayJobsApplied();
        System.out.println();
    }
    
    public JobSeeker createJobSeeker() {
        System.out.print("Enter student ID: ");
        String studentID = scanner.nextLine();

        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        int age = Validation.getValidInteger("Enter age: ");

        System.out.print("Enter location: ");
        String location = scanner.nextLine();

        System.out.print("Enter desired job type: ");
        String desiredJobType = scanner.nextLine();

        JobSeeker newSeeker = new JobSeeker(studentID, name, age, location, desiredJobType);

        System.out.print("How many skills would you like to add? ");
        int skillCount;
        try {
            skillCount = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            skillCount = 0;
        }

        for (int i = 0; i < skillCount; i++) {
            System.out.println("Enter details for skill " + (i + 1) + ":");
            Skill newSkill = Skill.createSkillFromInput();
            newSeeker.addSkill(newSkill);
        }

        addJobSeeker(newSeeker);
        
        return newSeeker;
    }
    
    public void addJobSeekerViaInput() {
        System.out.println("\nAdding a new Job Seeker");
        System.out.println("-------------------------");
        //collect input from user
        System.out.print("Enter student ID: ");
        String studentID = scanner.nextLine();

        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        int age = Validation.getValidInteger("Enter age: ");

        System.out.print("Enter location: ");
        String location = scanner.nextLine();

        System.out.print("Enter desired job type: ");
        String desiredJobType = scanner.nextLine();

        JobSeeker newSeeker = new JobSeeker(studentID, name, age, location, desiredJobType);

        System.out.print("How many skills would you like to add? ");
        int skillCount;
        try {
            skillCount = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            skillCount = 0;
        }

        for (int i = 0; i < skillCount; i++) {
             System.out.println("\nEnter details for skill " + (i + 1) + ":");
             Skill newSkill = Skill.createSkillFromInput();
             newSeeker.addSkill(newSkill);
        }
        //apply changes
        System.out.println("");
        addJobSeeker(newSeeker);
    }
    
    public void updateJobSeekerViaInput() {
        //check if the jobSeeker list is empty
        if (jobSeekers.isEmpty()) {
            System.out.println("No job seekers to update.");
            return;
        }

        displayAllJobSeekers(); // show current job seekers

        int choice = Validation.getValidInteger(0, jobSeekers.getNumberOfEntries(),"Enter the number of the job seeker to update (1 - " + jobSeekers.getNumberOfEntries() + "), or 0 to cancel: ");

        if (choice == 0) {
            System.out.println("Update cancelled.");
            return;
        }
        if (choice >= 1 && choice <= jobSeekers.getNumberOfEntries()) {
            JobSeeker seekerToUpdate = jobSeekers.getEntry(choice);

            System.out.println("\nUpdating Job Seeker: " + seekerToUpdate.getName());
            //user can enter new details or press enter to skip the part
            System.out.print("Enter new name (press Enter to keep '" + seekerToUpdate.getName() + "'): ");
            String name = scanner.nextLine();
            if (!name.isEmpty()) seekerToUpdate.setName(name); //apply changes

            System.out.print("Enter new age (or press Enter to keep '" + seekerToUpdate.getAge() + "'): ");
            String ageInput = scanner.nextLine();
            if (!ageInput.isEmpty()) {
                try {
                    int age = Integer.parseInt(ageInput);
                    seekerToUpdate.setAge(age);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid age input. Keeping old age.");
                }
            }

            System.out.print("Enter new location (press Enter to keep '" + seekerToUpdate.getLocation() + "'): ");
            String location = scanner.nextLine();
            if (!location.isEmpty()) seekerToUpdate.setLocation(location);

            System.out.print("Enter new desired job type (press Enter to keep '" + seekerToUpdate.getDesiredJobType() + "'): ");
            String jobType = scanner.nextLine();
            if (!jobType.isEmpty()) seekerToUpdate.setDesiredJobType(jobType);

            System.out.print("Do you want to update skills? (Y/N): ");
            String updateSkills = scanner.nextLine();
            while(!updateSkills.equalsIgnoreCase("Y") && !updateSkills.equalsIgnoreCase("N")){
                System.out.println("Invalid input. Please enter the valid option.");
                System.out.print("Do you want to update skills? (Y/N): ");
                updateSkills = scanner.nextLine();
            }
            if (updateSkills.equalsIgnoreCase("Y")) {
                seekerToUpdate.getSkills().clear();
                System.out.print("Enter number of new skills: ");
                int skillCount = scanner.nextInt();
                scanner.nextLine(); // consume newline
                for (int i = 0; i < skillCount; i++) {
                    System.out.println("Enter details for skill " + (i + 1) + ":");
                    Skill newSkill = Skill.createSkillFromInput();
                    seekerToUpdate.addSkill(newSkill);
                }
            }

            System.out.println("\nJob seeker updated successfully!");
        } else {
            System.out.println("Invalid choice. No job seeker updated.");
        }
    }
    
    public void removeJobSeekerViaInput() {
        if (jobSeekers.isEmpty()) {
            System.out.println("No job seekers to remove.");
            return;
        }

        displayAllJobSeekers(); // Show job seekers so user can choose

        int choice = Validation.getValidInteger("Enter the number of the job seeker to remove (1 - " + jobSeekers.getNumberOfEntries() + "): ");

        if (choice >= 1 && choice <= jobSeekers.getNumberOfEntries()) {
            JobSeeker seekerToRemove = jobSeekers.getEntry(choice);
            System.out.println(seekerToRemove.getName() + " from " + seekerToRemove.getLocation());
            System.out.print("Are you sure you want to remove this applicant? (Y/N):");
            
            String confirm = scanner.nextLine();

            if (confirm.equalsIgnoreCase("Y")) {
                //Remove seeker from all jobs they applied to
                if (seekerToRemove.getJobsApplied() != null) {
                    for (int i = 1; i <= seekerToRemove.getJobsApplied().getNumberOfEntries(); i++) {
                        Jobs appliedJob = seekerToRemove.getJobsApplied().getEntry(i);
                        appliedJob.getAppliedJobSeeker().remove(seekerToRemove); // Remove this seeker from job
                    }
                    // Clear their job list to avoid memory links
                    seekerToRemove.getJobsApplied().clear();
                }

                removeJobSeeker(seekerToRemove);
                System.out.println("Job seeker removed successfully.");
            } else {
                System.out.println("Job seeker removal cancelled.");
            }
        } else {
            System.out.println("Invalid choice. No job seeker removed.");
        }
    }

    
    public void searchJobSeekers() {
        if (jobSeekers.isEmpty()) {
            System.out.println("No applicants available to search.");
            return;
        }

        System.out.println("\nSearch job seekers by:");
        System.out.println("1. Name");
        System.out.println("2. Age");
        System.out.println("3. Location");
        System.out.println("4. Desired Job Type");
        System.out.println("5. Skill");
        int choice = Validation.getValidInteger(1,5,"Enter your choice: ");

        boolean found = false;
        String keyword = "";
        int ageToSearch = 0;
        
        //int need to have seperate validation
        if (choice == 2) {
            ageToSearch = Validation.getValidInteger("Enter age to search: ");
        } else if (choice >= 1 && choice <= 5) {
            System.out.print("Enter keyword to search: ");
            keyword = scanner.nextLine().toLowerCase();
        } else {
            System.out.println("Invalid choice.");
            return;
        }

        System.out.println("\nSearch Results:");
        for (int i = 1; i <= jobSeekers.getNumberOfEntries(); i++) {
            JobSeeker seeker = jobSeekers.getEntry(i);
            boolean match = false;

            switch (choice) {
                case 1:
                    match = seeker.getName().toLowerCase().contains(keyword); //search by keyword and ignore case sensitivity
                    break;
                case 2:
                    match = seeker.getAge() == ageToSearch;
                    break;
                case 3:
                    match = seeker.getLocation().toLowerCase().contains(keyword);
                    break;
                case 4:
                    match = seeker.getDesiredJobType().toLowerCase().contains(keyword);
                    break;
                case 5:
                    for (int j = 1; j <= seeker.getSkills().getNumberOfEntries(); j++) {
                        if (seeker.getSkills().getEntry(j).getSkillName().toLowerCase().contains(keyword)) {
                            match = true;
                            break;
                        }
                    }
                    break;
            }
            //show the result
            if (match) {
                found = true;
                displayJobSeeker(seeker,i);
                System.out.println();
            }
        }

        if (!found) {
            System.out.println("No applicants found matching your search.");
        }
    }



    public boolean removeJobSeeker(JobSeeker seeker) {
        for (int i = 0; i < jobSeekers.getNumberOfEntries(); i++) {
            if (jobSeekers.getEntry(i + 1).equals(seeker)) {
                jobSeekers.remove(i + 1);
                return true;
            }
        }
        return false;
    }
    
    public boolean removeJobSeeker(String studentID) {
        for (int i = 0; i < jobSeekers.getNumberOfEntries(); i++) {
            if (jobSeekers.getEntry(i+1).getStudentID().equals(studentID)) {
                jobSeekers.remove(i+1);
                System.out.println("Job seeker removed successfully!");
                return true;
            }
        }
        System.out.println("Job seeker not found!");
        return false;
    }
    
    


    // Helper method to truncate long strings
    private String truncate(String str, int maxLength) {
        if (str == null) return "";
        return str.length() > maxLength ? str.substring(0, maxLength - 3) + "..." : str;
    }
    
    public boolean isEmpty(){
       return jobSeekers.isEmpty();
   }

   public void displaySkiils(String studentID){
       //get the jobSeeker by studentID
       for (int i = 0; i < jobSeekers.getNumberOfEntries(); i++) {
            JobSeeker seeker = jobSeekers.getEntry(i + 1);
            if (seeker.getStudentID().equals(studentID)) {
                if (!seeker.getSkills().isEmpty()) {
                System.out.println("Skills for student ID (" + studentID + ")");
                seeker.displaySkills();  //every seeker contains a skill list
                return;
                }
                System.out.println("No skills listed for this job seeker.");
            }
        }
   }
   
   
   
   public void generateReport() {
        if (jobSeekers.isEmpty()) {
            System.out.println("No job seekers available for report.");
            return;
        }

        System.out.println("Generate Report:");
        System.out.println("1. All Job Seekers");
        System.out.println("2. Only Job Seekers with Applied Jobs");
        System.out.println("3. Only Job Seekers without Applied Jobs");

        int choice = Validation.getValidInteger(1, 3, "Enter your choice: ");

        String title = switch (choice) {
            case 1 -> "REPORT: ALL JOB SEEKERS";
            case 2 -> "REPORT: JOB SEEKERS WITH APPLIED JOBS";
            case 3 -> "REPORT: JOB SEEKERS WITHOUT APPLIED JOBS";
            default -> "REPORT";
        };

        String headerFormat = "%-5s | %-15s | %-20s | %-5s | %-15s | %-20s%n";
        String divider = "-------------------------------------------------------------------------------------------";
        String seekerFormat = "%-5d | %-15s | %-20s | %-5d | %-15s | %-20s%n";

        System.out.println("\n" + title);
        System.out.println(divider);
        System.out.printf(headerFormat, "No.", "Student ID", "Name", "Age", "Location", "Desired Job");
        System.out.println(divider);

        int count = 0;
        for (int i = 1; i <= jobSeekers.getNumberOfEntries(); i++) {
            JobSeeker seeker = jobSeekers.getEntry(i);
            boolean hasJobs = seeker.getJobsApplied() != null && !seeker.getJobsApplied().isEmpty();

            if ((choice == 2 && hasJobs) || (choice == 3 && !hasJobs) || choice == 1) {
                count++;
                System.out.printf(seekerFormat,
                        count,
                        truncate(seeker.getStudentID(), 15),
                        truncate(seeker.getName(), 20),
                        seeker.getAge(),
                        truncate(seeker.getLocation(), 15),
                        truncate(seeker.getDesiredJobType(), 20));
            }
        }

        if (count == 0) {
            System.out.println("No job seekers matched your criteria.");
        } else {
            System.out.println(divider);
        }
    }

}
