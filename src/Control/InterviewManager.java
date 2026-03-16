package Control;

import ADT.ArrayList;
import ADT.SortedLinkedList;
import Entity.Interview;
import Entity.JobSeeker;
import Entity.Jobs;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import Utility.Validation;
import java.util.Scanner;
/**
*
* @author Phung Jian Thong
*/
public class InterviewManager {
    private final ArrayList<Interview> waitingList;
    private final ArrayList<Interview> scheduledInterviews;
    private final Scanner scanner;
    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private final DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

    public InterviewManager() {
        this.waitingList = new ArrayList<>();
        this.scheduledInterviews = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    public void addToWaitingList(Jobs job, JobSeeker jobSeeker) {
        Interview interview = new Interview(job, jobSeeker, null, null);
        waitingList.add(interview);
        System.out.println(jobSeeker.getName() + " added to interview waiting list for " + job.getJobTitle());
    }

    public void scheduleInterviewFromWaitingList() {
        if (waitingList.isEmpty()) {
            System.out.println("No applicants in waiting list.");
            return;
        }

        System.out.println("\n=== APPLICANTS IN WAITING LIST ===");
        displayWaitingList();

        // Updated to include 0 as cancel option
        int index = Validation.getValidInteger(0, waitingList.getNumberOfEntries(), 
                "Select applicant to schedule (1-" + waitingList.getNumberOfEntries() + "), or 0 to cancel: ");

        // Check if user chose to cancel
        if (index == 0) {
            System.out.println("Interview scheduling cancelled.");
            return;
        }

        Interview interview = waitingList.getEntry(index);

        System.out.println("\nScheduling interview for:");
        System.out.println("Job: " + interview.getJob().getJobTitle());
        System.out.println("Applicant: " + interview.getJobSeeker().getName());

        LocalDate date = getValidDate();
        LocalTime time = getValidTime();

        interview.setDate(date);
        interview.setTime(time);

        scheduledInterviews.add(interview);
        waitingList.remove(index);

        System.out.println("\nInterview scheduled successfully:");
        System.out.println("ID: " + interview.getInterviewID());
        System.out.println("Date: " + date.format(dateFormatter));
        System.out.println("Time: " + time.format(timeFormatter));
    }

    private LocalDate getValidDate() {
        //make sure the date format is correct
        while (true) {
            System.out.print("Enter interview date (YYYY-MM-DD): ");
            try {
                return LocalDate.parse(scanner.nextLine(), dateFormatter);
            } catch (Exception e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        }
    }

    private LocalTime getValidTime() {
        while (true) {
            System.out.print("Enter interview time (HH:MM): ");
            try {
                return LocalTime.parse(scanner.nextLine(), timeFormatter);
            } catch (Exception e) {
                System.out.println("Invalid time format. Please use HH:MM.");
            }
        }
    }

    public void displayWaitingList() {
        if (waitingList.isEmpty()) {
            System.out.println("Waiting list is empty.");
            return;
        }

        System.out.printf("%-5s %-12s %-20s %-12s %-20s %-15s\n", 
                "No.", "Job ID", "Job Title", "Student ID", "Applicant", "Status");
        for (int i = 1; i <= waitingList.getNumberOfEntries(); i++) {
            Interview interview = waitingList.getEntry(i);
            System.out.printf("%-5d %-12s %-20s %-12s %-20s %-15s\n",
                    i,
                    truncate(interview.getJob().getJobId(), 12),
                    truncate(interview.getJob().getJobTitle(), 20),
                    truncate(interview.getJobSeeker().getStudentID(), 12),
                    truncate(interview.getJobSeeker().getName(), 20),
                    "Pending Schedule");
        }
    }

    public void displayScheduledInterviews() {
        if (scheduledInterviews.isEmpty()) {
            System.out.println("No interviews scheduled.");
            return;
        }

        // Sort by date and time
        sortInterviewsByDateTime();

        System.out.println("\n=== SCHEDULED INTERVIEWS (Sorted by Date/Time) ===");
        System.out.printf("%-8s %-12s %-20s %-12s %-20s %-12s %-8s %-10s\n", 
                "ID", "Job ID", "Job Title", "Student ID", "Applicant", "Date", "Time", "Result");

        for (int i = 1; i <= scheduledInterviews.getNumberOfEntries(); i++) {
            Interview interview = scheduledInterviews.getEntry(i);
            System.out.printf("%-8s %-12s %-20s %-12s %-20s %-12s %-8s %-10s\n",
                    interview.getInterviewID(),
                    truncate(interview.getJob().getJobId(), 12),
                    truncate(interview.getJob().getJobTitle(), 20),
                    truncate(interview.getJobSeeker().getStudentID(), 12),
                    truncate(interview.getJobSeeker().getName(), 20),
                    interview.getDate().format(dateFormatter),
                    interview.getTime().format(timeFormatter),
                    interview.getResult());
        }
    }

    private void sortInterviewsByDateTime() {
        // Simple bubble sort
        int n = scheduledInterviews.getNumberOfEntries();
        for (int i = 1; i <= n - 1; i++) {
            for (int j = 1; j <= n - i; j++) {
                Interview current = scheduledInterviews.getEntry(j);
                Interview next = scheduledInterviews.getEntry(j + 1);
                
                if (current.getDate().isAfter(next.getDate()) || 
                    (current.getDate().equals(next.getDate()) && 
                     current.getTime().isAfter(next.getTime()))) {
                    scheduledInterviews.replace(j, next);
                    scheduledInterviews.replace(j + 1, current);
                }
            }
        }
    }

    public void updateInterviewResult(JobManager jobManager) {  // Added JobManager parameter
        if (scheduledInterviews.isEmpty()) {
            System.out.println("No interviews to update.");
            return;
        }

        displayScheduledInterviews();

        int index = Validation.getValidInteger(1, scheduledInterviews.getNumberOfEntries(), 
                "Select interview to update (1-" + scheduledInterviews.getNumberOfEntries() + "): ");

        Interview interview = scheduledInterviews.getEntry(index);

        System.out.println("\nCurrent Result: " + interview.getResult());
        System.out.println("1. Passed");
        System.out.println("2. Failed");
        System.out.println("0. Cancel");

        int choice = Validation.getValidInteger(0, 2, "Select result: ");

        switch (choice) {
            case 1:
                interview.setResult("Passed");
                // Update job status to "Not Available"
                Jobs jobClosed = interview.getJob();
                jobClosed.setStatus("Not Available");
                // Now update JobApplied status for the JobSeeker
                JobSeeker applicant = interview.getJobSeeker(); // Assuming the interview has an applicant field
                SortedLinkedList<Jobs> jobsApplied = applicant.getJobsApplied();

                // Loop through all jobs applied by this applicant and find the matching job
                for (int i = 1; i <= jobsApplied.getNumberOfEntries(); i++) {
                    Jobs jobApplied = jobsApplied.getEntry(i);
                    if (jobApplied.getJobId().equals(jobClosed.getJobId())) {
                        jobApplied.setStatus("Passed"); 
                        break;
                    }
                }
                System.out.println("Interview marked as Passed..");
                break;
            case 2:
                interview.setResult("Failed");
                 // Update JobApplied status for the applicant
                JobSeeker failedApplicant = interview.getJobSeeker();
                SortedLinkedList<Jobs> failedJobsApplied = failedApplicant.getJobsApplied();

                for (int i = 1; i <= failedJobsApplied.getNumberOfEntries(); i++) {
                    Jobs jobApplied = failedJobsApplied.getEntry(i);
                    if (jobApplied.getJobId().equals(interview.getJob().getJobId())) {
                        jobApplied.setStatus("Rejected");
                        System.out.println("Job application status updated to 'Failed'.");
                        break;
                    }
                }
                System.out.println("Interview marked as Failed.");
                break;
            default:
                System.out.println("Update cancelled.");
        }
    }

    public void filterSuccessfulApplicants() {
        if (scheduledInterviews.isEmpty()) {
            System.out.println("No interviews conducted yet.");
            return;
        }

        ArrayList<Interview> successfulApplicants = new ArrayList<>();

        for (int i = 1; i <= scheduledInterviews.getNumberOfEntries(); i++) {
            Interview interview = scheduledInterviews.getEntry(i);
            if (interview.getResult().equals("Passed")) {
                successfulApplicants.add(interview);
            }
        }

        if (successfulApplicants.isEmpty()) {
            System.out.println("No successful applicants found.");
            return;
        }

        System.out.println("\n=== SUCCESSFUL APPLICANTS ===");
        System.out.printf("%-12s %-20s %-12s %-20s %-15s\n", 
                "Student ID", "Applicant", "Job ID", "Job Title", "Interview Date");

        for (int i = 1; i <= successfulApplicants.getNumberOfEntries(); i++) {
            Interview interview = successfulApplicants.getEntry(i);
            System.out.printf("%-12s %-20s %-12s %-20s %-15s\n",
                    truncate(interview.getJobSeeker().getStudentID(), 12),
                    truncate(interview.getJobSeeker().getName(), 20),
                    truncate(interview.getJob().getJobId(), 12),
                    truncate(interview.getJob().getJobTitle(), 20),
                    interview.getDate().format(dateFormatter));
        }
    }

    private String truncate(String str, int maxLength) {
        if (str.length() <= maxLength) {
            return str;
        }
        return str.substring(0, maxLength - 3) + "...";
    }
    
    public ArrayList<Interview> getWaitingList() {
        return waitingList;
    }

    public ArrayList<Interview> getScheduledInterviews() {
        return scheduledInterviews;
    }
    
    public void displayUpcomingInterviewsReport() {
        if (scheduledInterviews.isEmpty()) {
            System.out.println("No interviews scheduled.");
            return;
        }

        // Sort by date and time
        sortInterviewsByDateTime();

        System.out.println("\n==============================================================================================");
        System.out.println("                              UPCOMING INTERVIEWS REPORT");
        System.out.println("==============================================================================================");
        System.out.printf("%-8s %-12s %-20s %-12s %-20s %-12s %-8s\n", 
                "ID", "Job ID", "Job Title", "Student ID", "Applicant", "Date", "Time");
        System.out.println("----------------------------------------------------------------------------------------------");

        LocalDate today = LocalDate.now();
        boolean hasUpcomingInterviews = false;

        for (int i = 1; i <= scheduledInterviews.getNumberOfEntries(); i++) {
            Interview interview = scheduledInterviews.getEntry(i);

            // Only show if status is Pending and date is today or in future
            if (interview.getResult().equals("Pending") && 
                (interview.getDate().isAfter(today) || interview.getDate().equals(today))) {

                System.out.printf("%-8s %-12s %-20s %-12s %-20s %-12s %-8s\n",
                        interview.getInterviewID(),
                        truncate(interview.getJob().getJobId(), 12),
                        truncate(interview.getJob().getJobTitle(), 20),
                        truncate(interview.getJobSeeker().getStudentID(), 12),
                        truncate(interview.getJobSeeker().getName(), 20),
                        interview.getDate().format(dateFormatter),
                        interview.getTime().format(timeFormatter));
                hasUpcomingInterviews = true;
            }
        }

        if (!hasUpcomingInterviews) {
            System.out.println("No upcoming interviews found.");
        }

        System.out.println("==============================================================================================\n");
    }

}