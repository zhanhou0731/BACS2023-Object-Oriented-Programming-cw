
package Control;

import ADT.SortedLinkedList;
import Utility.Validation;
import Entity.JobSeeker;
import Entity.Jobs;
/**
*
* @author Seow Zhan Hou
*/
public class ApplicationManager {
    private final JobSeekerManager jobSeekerManager;
    private final JobManager jobManager;

    public ApplicationManager(JobSeekerManager jobSeekerManager, JobManager jobManager) {
        this.jobSeekerManager = jobSeekerManager;
        this.jobManager = jobManager;
    }

   public void jobApplication() {
        System.out.println("=== Job Seekers ===");
        jobSeekerManager.displayAllJobSeekers();

        if (jobSeekerManager.isEmpty()) {
            System.out.println("No job seekers available. Please create a new profile.");
            jobSeekerManager.addJobSeekerViaInput(); // You should have this method
        }
        
        String getSeekerIndexPrompt = "Enter the job seeker index to select (or 0 to create new): ";
        int jsIndex = Validation.getValidInteger(0, jobSeekerManager.getAllJobSeekers().getNumberOfEntries(),getSeekerIndexPrompt);

        JobSeeker selectedSeeker;
        if (jsIndex == 0) {
            selectedSeeker = jobSeekerManager.createJobSeeker(); // Assumes method returns JobSeeker
        } else {
            selectedSeeker = jobSeekerManager.getJobSeeker(jsIndex);
        }
        
        if (jobManager.getAllJobs().isEmpty()) {
            System.out.println("No jobs available to apply for at the moment.");
            return;
        }
        
        System.out.println("\n=== Available Jobs ===");
        jobManager.displayJobsWithoutApplicant();

         String getJobIndexPrompt = "\nEnter the job index to apply for: ";
         int jobIndex = Validation.getValidInteger(1, jobManager.getAllJobs().getNumberOfEntries(), getJobIndexPrompt);

        Jobs selectedJob = jobManager.getJob(jobIndex);

        if (!selectedJob.getStatus().equalsIgnoreCase("Available")) {
            System.out.println("Sorry, this job is not available.");
            return;
        }

        // Check if job seeker has already applied for this job
        SortedLinkedList<Jobs> jobsApplied = selectedSeeker.getJobsApplied();
        for (int i = 1; i <= jobsApplied.getNumberOfEntries(); i++) {
            if (jobsApplied.getEntry(i).getJobId().equals(selectedJob.getJobId())) {
                System.out.println("You have already applied for this job!");
                return;
            }
        }

        // Apply
        selectedSeeker.addJobApplied(selectedJob);
        selectedJob.addJobSeeker(selectedSeeker);

        System.out.println("Application submitted successfully!");
    }
}
