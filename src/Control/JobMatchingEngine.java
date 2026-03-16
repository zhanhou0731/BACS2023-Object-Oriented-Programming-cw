package Control;

import ADT.ArrayList;
import ADT.SortedLinkedList;
import Utility.Validation;
import Entity.Interview;
import Entity.JobSeeker;
import Entity.Jobs;
import Entity.Skill;
/**
*
* @author Lim Jun Jie
*/
public class JobMatchingEngine {
    private final JobSeekerManager jobSeekerManager;
    private final JobManager jobManager;
    private final InterviewManager interviewManager;

    public JobMatchingEngine(JobSeekerManager seekerManager, JobManager jobManager, InterviewManager interviewManager) {
        this.jobSeekerManager = seekerManager;
        this.jobManager = jobManager;
        this.interviewManager = interviewManager;
    }

    public void evaluateJobApplications() {
        if (jobManager.isEmpty()) {
            System.out.println("No jobs available for evaluation.");
            return;
        }

        SortedLinkedList<Jobs> allJobs = jobManager.getAllJobs();
        
        for (int i = 1; i <= allJobs.getNumberOfEntries(); i++) {
            Jobs job = allJobs.getEntry(i);
            System.out.println("\nEvaluating applicants for: " + job.getJobTitle() + " at " + job.getCompany() + "("+ job.getLocation() + ")");
            
            ArrayList<JobSeeker> applicants = job.getAppliedJobSeeker();
            
            if (applicants.isEmpty()) {
                System.out.println("No applicants for this job.");
                continue;
            }

            ArrayList<MatchResult> matchResults = new ArrayList<>();
            
            // Evaluate each applicant
            for (int j = 1; j <= applicants.getNumberOfEntries(); j++) {
                JobSeeker applicant = applicants.getEntry(j);
                // Skip applicants who already have a job with status "Passed"
                if (hasPassedJob(applicant)) {
                    System.out.println("Skipping " + applicant.getName() + " - already has a passed interview");
                    continue;
                }
                double score = calculateApplicantScore(applicant, job);
                matchResults.add(new MatchResult(applicant, score));
            }

            // Sort results by score (highest first)
            sortMatchResults(matchResults);

            // Display top 3 applicants
            displayTopApplicants(matchResults, job);
        }
    }

    private double calculateApplicantScore(JobSeeker applicant, Jobs job) {
        double totalScore = 0;
        
        // 1. Skill Match (50% weight)
        double skillScore = calculateSkillMatchScore(applicant, job);
        totalScore += skillScore * 0.5;
        
        // 2. Location Match (30% weight)
        if (applicant.getLocation().equalsIgnoreCase(job.getLocation())) {
            totalScore += 30;
        }
        
        // 3. Job Title Match (20% weight)
        if (applicant.getDesiredJobType().equalsIgnoreCase(job.getJobTitle())) {
            totalScore += 20;
        }
        
        return totalScore;
    }

    private double calculateSkillMatchScore(JobSeeker applicant, Jobs job) {
        double skillScore = 0;
        int requiredSkillsCount = job.getSkillsRequired().getNumberOfEntries();
        
        if (requiredSkillsCount == 0) return 0;
        
        for (int i = 1; i <= applicant.getSkills().getNumberOfEntries(); i++) {
            Skill applicantSkill = applicant.getSkills().getEntry(i);
            
            for (int j = 1; j <= requiredSkillsCount; j++) {
                Skill requiredSkill = job.getSkillsRequired().getEntry(j);
                
                // Flexible skill name matching
                if (isSkillMatch(applicantSkill.getSkillName(), requiredSkill.getSkillName())) {
                    // Score based on proficiency level
                    skillScore += calculateProficiencyScore(
                        applicantSkill.getProficiency(), 
                        requiredSkill.getProficiency()
                    );
                    break;
                }
            }
        }
        
        // Normalize to 100 based on job requirements
        return (skillScore / requiredSkillsCount) * 100;
    }

    private boolean isSkillMatch(String applicantSkill, String requiredSkill) {
        // Case-insensitive contains check in both directions
        return applicantSkill.toLowerCase().contains(requiredSkill.toLowerCase()) ||
               requiredSkill.toLowerCase().contains(applicantSkill.toLowerCase());
    }

    private double calculateProficiencyScore(String applicantLevel, String requiredLevel) {
        int applicantScore = getProficiencyValue(applicantLevel);
        int requiredScore = getProficiencyValue(requiredLevel);
        
        if (applicantScore >= requiredScore) {
            return 1.0; // Full points for meeting or exceeding requirement
        } else {
            return 0.5 * (applicantScore / (double) requiredScore); // Partial credit
        }
    }

    private int getProficiencyValue(String proficiency) {
        switch (proficiency.toUpperCase()) {
            case Skill.EXPERT: return 3;
            case Skill.INTERMEDIATE: return 2;
            case Skill.BEGINNER: return 1;
            default: return 0;
        }
    }

    private void sortMatchResults(ArrayList<MatchResult> results) {
        // Simple bubble sort for descending order
        int n = results.getNumberOfEntries();
        for (int i = 1; i <= n - 1; i++) {
            for (int j = 1; j <= n - i; j++) {
                MatchResult current = results.getEntry(j);
                MatchResult next = results.getEntry(j + 1);
                
                if (current.getScore() < next.getScore()) {
                    results.replace(j, next);
                    results.replace(j + 1, current);
                }
            }
        }
    }

    private void displayTopApplicants(ArrayList<MatchResult> results, Jobs job) {
        int displayCount = Math.min(3, results.getNumberOfEntries());
        
        System.out.println("\nTop " + displayCount + " applicants:");
        System.out.println("--------------------------------------------------");
        System.out.printf("%-20s %-15s %-10s %-10s\n", 
            "Name", "Location", "Job Match", "Score");
        System.out.println("--------------------------------------------------");
        
        for (int i = 1; i <= displayCount; i++) {
            MatchResult result = results.getEntry(i);
            JobSeeker applicant = result.getSeeker();
            
            String jobMatch = applicant.getDesiredJobType().equalsIgnoreCase(job.getJobTitle()) 
                ? "YES" : "NO";
            
            String locationMatch = applicant.getLocation().equalsIgnoreCase(job.getLocation())
                ? "YES" : "NO";
            
            System.out.printf("%-20s %-15s %-10s %-10.2f\n",
                applicant.getName(),
                applicant.getLocation(),
                jobMatch,
                result.getScore());
        }
        
        if (results.getNumberOfEntries() > 3) {
            System.out.println("... and " + (results.getNumberOfEntries() - 3) + " more applicants");
        }
    }

    private class MatchResult {
        private JobSeeker seeker;
        private double score;

        public MatchResult(JobSeeker seeker, double score) {
            this.seeker = seeker;
            this.score = score;
        }

        public JobSeeker getSeeker() {
            return seeker;
        }

        public double getScore() {
            return score;
        }
    }
    
    public void manualJobApproval() {
        if (jobManager.isEmpty()) {
            System.out.println("No jobs available for approval.");
            return;
        }

        // Display available jobs
        jobManager.displayJobs();
        int jobCount = jobManager.getAllJobs().getNumberOfEntries();

        // Get job selection
        int jobIndex = Validation.getValidInteger(1, jobCount, 
            "\nEnter job number to review applicants (1-" + jobCount + "): ");
        Jobs selectedJob = jobManager.getJob(jobIndex);

        // Get and evaluate applicants
        ArrayList<JobSeeker> applicants = selectedJob.getAppliedJobSeeker();

        if (applicants.isEmpty()) {
            System.out.println("No applicants for this job.");
            return;
        }

        // Calculate and display match results
        ArrayList<MatchResult> matchResults = new ArrayList<>();
        ArrayList<JobSeeker> skippedApplicants = new ArrayList<>();
        for (int i = 1; i <= applicants.getNumberOfEntries(); i++) {
            JobSeeker applicant = applicants.getEntry(i);
                if (hasPassedJob(applicant)) {
                skippedApplicants.add(applicant);
                continue;
            }
            double score = calculateApplicantScore(applicant, selectedJob);
            matchResults.add(new MatchResult(applicant, score));
        }
        // Show skipped applicants if any
        if (!skippedApplicants.isEmpty()) {
            System.out.println("\nSkipped applicants (already have passed interviews):");
            for (int i = 1; i <= skippedApplicants.getNumberOfEntries(); i++) {
                JobSeeker skipped = skippedApplicants.getEntry(i);
                System.out.println("- " + skipped.getName() + " (" + skipped.getStudentID() + ")");
            }
        }
        sortMatchResults(matchResults);

        // Display detailed applicant information
        displayApplicantDetails(matchResults, selectedJob);

        // Get applicant selection
        int selection = Validation.getValidInteger(0, matchResults.getNumberOfEntries(),
            "\nEnter applicant number to review (1-" + matchResults.getNumberOfEntries() + 
            "), or 0 to cancel: ");

        if (selection > 0) {
            JobSeeker selectedApplicant = matchResults.getEntry(selection).getSeeker();

            // Show action menu
            System.out.println("\nSelected Applicant: " + selectedApplicant.getName());
            System.out.println("1. Approve and schedule interview");
            System.out.println("2. Reject application");
            System.out.println("0. Cancel");

            int action = Validation.getValidInteger(0, 2, "Choose action (0-2): ");

            switch (action) {
                case 1: // Approve
                    approveApplicant(selectedApplicant, selectedJob);
                    break;
                case 2: // Reject
                    rejectApplicant(selectedApplicant, selectedJob);
                    break;
                default: // Cancel
                    System.out.println("Action cancelled.");
            }
        }
    }

    private void displayApplicantDetails(ArrayList<MatchResult> results, Jobs job) {
        System.out.println("\nDetailed Applicant Evaluation for: " + job.getJobId()+ " ("+ job.getJobTitle() + ")");
        System.out.println("==================================================");
        
        for (int i = 1; i <= results.getNumberOfEntries(); i++) {
            MatchResult result = results.getEntry(i);
            JobSeeker applicant = result.getSeeker();
            
            System.out.println("\nApplicant #" + i + ": " + applicant.getName());
            System.out.println("--------------------------------------------------");
            System.out.println("Student ID: " + applicant.getStudentID());
            System.out.println("Age: " + applicant.getAge());
            System.out.printf("Overall Match Score: %.2f/100\n", result.getScore());
            System.out.println("Location: " + applicant.getLocation() + 
                 " (" + (applicant.getLocation().equalsIgnoreCase(job.getLocation()) ? "MATCH" : "NO MATCH") + ")");
            System.out.println("Desired Job: " + applicant.getDesiredJobType() + 
                 " (" + (applicant.getDesiredJobType().equalsIgnoreCase(job.getJobTitle()) ? "MATCH" : "NO MATCH") + ")");
            
            // Display skills comparison
            System.out.println("\nSkills Evaluation:");
            System.out.printf("%-20s %-15s %-15s %-10s\n", 
                "Skill", "Applicant", "Required", "Match");
            System.out.println("--------------------------------------------------");
            
            for (int j = 1; j <= applicant.getSkills().getNumberOfEntries(); j++) {
                Skill appSkill = applicant.getSkills().getEntry(j);
                boolean matched = false;
                String reqLevel = "N/A";
                
                for (int k = 1; k <= job.getSkillsRequired().getNumberOfEntries(); k++) {
                    Skill jobSkill = job.getSkillsRequired().getEntry(k);
                    if (isSkillMatch(appSkill.getSkillName(), jobSkill.getSkillName())) {
                        matched = true;
                        reqLevel = jobSkill.getProficiency();
                        break;
                    }
                }
                
                System.out.printf("%-20s %-15s %-15s %-10s\n",
                    truncate(appSkill.getSkillName(), 20),
                    appSkill.getProficiency(),
                    matched ? reqLevel : "N/A",
                    matched ? "YES" : "NO");
            }
            
            System.out.println("--------------------------------------------------");
        }
    }

    private void approveApplicant(JobSeeker applicant, Jobs job) {
        System.out.println("\nApproving " + applicant.getName() + " for " + job.getJobTitle());

        // Add to interview waiting list
        interviewManager.addToWaitingList(job, applicant);
        
        SortedLinkedList<Jobs> jobsApplied = applicant.getJobsApplied();
        for (int i = 1; i <= jobsApplied.getNumberOfEntries(); i++) {
                Jobs appliedJob = jobsApplied.getEntry(i);
                if (appliedJob.equals(job)) {
                    appliedJob.setStatus("Pending");
                    System.out.println("Application status set to Pending.");
                    return;
                }
            }

        System.out.println(applicant.getName() + " has been added to interview waiting list.");
    }
    
    private void rejectApplicant(JobSeeker applicant, Jobs job) {
        System.out.println("\nRejecting " + applicant.getName() + " for " + job.getJobTitle());

        // Remove applicant from job
        job.getAppliedJobSeeker().remove(applicant);

          SortedLinkedList<Jobs> jobsApplied = applicant.getJobsApplied();

            // Search for the matching job in the list and update its status
            for (int i = 1; i <= jobsApplied.getNumberOfEntries(); i++) {
                Jobs appliedJob = jobsApplied.getEntry(i);
                if (appliedJob.equals(job)) {
                    appliedJob.setStatus("Rejected");
                    return;
                }
            }
        System.out.println("Application rejected successfully.");
    }


    // Helper method to truncate long strings
    private String truncate(String str, int maxLength) {
        if (str == null || str.length() <= maxLength) {
            return str;
        }
        return str.substring(0, maxLength - 3) + "...";
    }
    
    private boolean hasPassedJob(JobSeeker applicant) {
        SortedLinkedList<Jobs> appliedJobs = applicant.getJobsApplied();
        for (int i = 1; i <= appliedJobs.getNumberOfEntries(); i++) {
            Jobs job = appliedJobs.getEntry(i);
            if ("Passed".equalsIgnoreCase(job.getStatus())) {
                return true;
            }
        }
        return false;
    }
    
    public void autoApproveTopApplicants() {
        if (jobManager.isEmpty()) {
            System.out.println("No jobs available for auto-approval.");
            return;
        }

        SortedLinkedList<Jobs> allJobs = jobManager.getAllJobs();

        for (int i = 1; i <= allJobs.getNumberOfEntries(); i++) {
            Jobs job = allJobs.getEntry(i);
            System.out.println("\nProcessing auto-approval for: " + job.getJobTitle() + " at " + job.getCompany());

            ArrayList<JobSeeker> applicants = job.getAppliedJobSeeker();

            if (applicants.isEmpty()) {
                System.out.println("No applicants for this job.");
                continue;
            }

            ArrayList<MatchResult> matchResults = new ArrayList<>();

            // Evaluate each applicant
            for (int j = 1; j <= applicants.getNumberOfEntries(); j++) {
                JobSeeker applicant = applicants.getEntry(j);

                // Skip if: already has passed job OR already in waiting/interview list for this job
                if (hasPassedJob(applicant) || isAlreadyInProcess(applicant, job)) {
                    System.out.println("Skipping " + applicant.getName() + 
                        (hasPassedJob(applicant) ? " - already has a passed interview" : 
                        " - already in process for this job"));
                    continue;
                }

                double score = calculateApplicantScore(applicant, job);
                matchResults.add(new MatchResult(applicant, score));
            }

            if (matchResults.isEmpty()) {
                System.out.println("No eligible applicants after filtering.");
                continue;
            }

            // Sort results by score (highest first)
            sortMatchResults(matchResults);

            // Auto-approve top 2 applicants with score >= 60
            int approvedCount = 0;
            for (int k = 1; k <= matchResults.getNumberOfEntries() && approvedCount < 2; k++) {
                MatchResult result = matchResults.getEntry(k);
                if (result.getScore() >= 60) {
                    approveApplicant(result.getSeeker(), job);
                    approvedCount++;
                }
            }

            if (approvedCount == 0) {
                System.out.println("No applicants met the minimum score requirement (>= 60)");
            } else {
                System.out.println("Auto-approved " + approvedCount + " applicants for this job");
            }
        }
    }
    
    private boolean isAlreadyInProcess(JobSeeker applicant, Jobs job) {
        // Check waiting list
        for (int i = 1; i <= interviewManager.getWaitingList().getNumberOfEntries(); i++) {
            Interview interview = interviewManager.getWaitingList().getEntry(i);
            if (interview.getJobSeeker().equals(applicant) && interview.getJob().equals(job)) {
                return true;
            }
        }

        // Check scheduled interviews
        for (int i = 1; i <= interviewManager.getScheduledInterviews().getNumberOfEntries(); i++) {
            Interview interview = interviewManager.getScheduledInterviews().getEntry(i);
            if (interview.getJobSeeker().equals(applicant) && interview.getJob().equals(job)) {
                return true;
            }
        }

        return false;
    }
    
    public void generateTopApplicantsReport() {
        if (jobManager.isEmpty()) {
            System.out.println("No jobs available for reporting.");
            return;
        }

        SortedLinkedList<Jobs> allJobs = jobManager.getAllJobs();

        System.out.println("\n===========================================================================================");
        System.out.println("                         TOP APPLICANTS REPORT BY JOB");
        System.out.println("===========================================================================================");
        System.out.printf("%-30s %-20s %-15s %-10s %-20s\n", 
            "Job Title", "Company", "Location", "Top Score", "Top Applicant");
        System.out.println("-------------------------------------------------------------------------------------------");

        for (int i = 1; i <= allJobs.getNumberOfEntries(); i++) {
            Jobs job = allJobs.getEntry(i);
            ArrayList<JobSeeker> applicants = job.getAppliedJobSeeker();

            if (applicants.isEmpty()) {
                System.out.printf("%-30s %-20s %-15s %-10s %-20s\n",
                    job.getJobTitle(),
                    job.getCompany(),
                    job.getLocation(),
                    "N/A",
                    "No applicants");
                continue;
            }

            MatchResult topResult = findTopApplicant(job);

            if (topResult != null) {
                System.out.printf("%-30s %-20s %-15s %-10.2f %-20s\n",
                    truncate(job.getJobTitle(), 30),
                    truncate(job.getCompany(), 20),
                    truncate(job.getLocation(), 15),
                    topResult.getScore(),
                    truncate(topResult.getSeeker().getName(), 20));
            } else {
                System.out.printf("%-30s %-20s %-15s %-10s %-20s\n",
                    job.getJobTitle(),
                    job.getCompany(),
                    job.getLocation(),
                    "N/A",
                    "No eligible applicants");
            }
        }
        System.out.println("===========================================================================================\n");
    }

    private MatchResult findTopApplicant(Jobs job) {
        ArrayList<JobSeeker> applicants = job.getAppliedJobSeeker();
        MatchResult topResult = null;
        double highestScore = -1;

        for (int j = 1; j <= applicants.getNumberOfEntries(); j++) {
            JobSeeker applicant = applicants.getEntry(j);

            // Skip applicants who already have a job with status "Passed"
            if (hasPassedJob(applicant)) {
                continue;
            }

            double score = calculateApplicantScore(applicant, job);

            if (score > highestScore) {
                highestScore = score;
                topResult = new MatchResult(applicant, score);
            }
        }

        return topResult;
    }

}




