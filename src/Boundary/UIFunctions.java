package Boundary;

import java.util.Scanner;
import Control.ApplicationManager;
import Control.InterviewManager;
import Control.JobManager;
import Control.JobMatchingEngine;
import Control.JobSeekerManager;
import Utility.Prompt;

public class UIFunctions {
    private final ApplicantUI applicantUI = new ApplicantUI();
    private final JobUI jobUI = new JobUI();
    private final MainUI mainUI = new MainUI();
    private final MatchingUI matchingUI = new MatchingUI();
    private InterviewManager interviewManager;
    static Scanner scanner = new Scanner(System.in);

    public static int getValidInteger(int min, int max) {
        int userInput;
        while (true) {
            try {
                System.out.print("\nEnter your choice: ");
                userInput = Integer.parseInt(scanner.nextLine());
                if (userInput >= min && userInput <= max) {
                    return userInput; // Return valid input
                } else {
                    System.out.println("Invalid input. Please enter a number between " + min + " and " + max + ".");
                }
            } catch (NumberFormatException ex) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
    }

    public void runInterface(JobSeekerManager seekerManager, JobManager jobManager) {
        this.interviewManager = new InterviewManager();
        int mainMenuInput;
        do {
            // Show Main Menu
            mainUI.MainMenu();
            mainMenuInput = getValidInteger(0, 4);

            switch (mainMenuInput) {
                case 1:
                    // Job Management Menu
                    int seekerMenuInput;
                    do {
                        jobUI.JobMenu();
                        seekerMenuInput = getValidInteger(0, 6);
                        switch (seekerMenuInput) {
                            case 1:
                                //list job
                                jobList(jobManager);
                                Prompt.waitForEnter(scanner);
                                break;
                            case 2:
                                //add job
                                jobManager.AddJobViaInput();
                                Prompt.waitForEnter(scanner);
                                break;
                            case 3:
                                //update job detail
                                jobManager.updateJobViaInput();
                                Prompt.waitForEnter(scanner);
                                break;
                            case 4:
                                //remove job
                                jobManager.removeJobViaInput();
                                Prompt.waitForEnter(scanner);
                                break;
                            case 5:
                                //seacrh job
                                jobManager.searchJobs();
                                Prompt.waitForEnter(scanner);
                                break;
                            case 6:
                                jobManager.generateLocationSortedReport();
                                Prompt.waitForEnter(scanner);
                                break;
                            case 0:
                                System.out.println("Returning to Main Menu...");
                                break;
                            default:
                                System.out.println("Invalid input.");
                                break;
                        }
                    } while (seekerMenuInput != 0);
                    break;

                case 2:
                    // Employer Menu
                    int employerMenuInput;
                    do {
                        applicantUI.ApplicantMenu();
                        employerMenuInput = getValidInteger(0, 7);
                        switch (employerMenuInput) {
                            case 1:
                                //Add Applicant
                                seekerManager.displayAllJobSeekers();
                                Prompt.waitForEnter(scanner);
                                break;

                            case 2:
                                ApplicationManager applicationManager = new ApplicationManager(seekerManager,jobManager);
                                applicationManager.jobApplication();
                                Prompt.waitForEnter(scanner);
                                break;
                            case 3:
                                seekerManager.addJobSeekerViaInput();
                                Prompt.waitForEnter(scanner);
                                break;
                            case 4:
                                seekerManager.updateJobSeekerViaInput();
                                Prompt.waitForEnter(scanner);
                                break;
                            case 5:
                                seekerManager.removeJobSeekerViaInput();
                                Prompt.waitForEnter(scanner);
                                break;
                            case 6:
                                seekerManager.searchJobSeekers();
                                Prompt.waitForEnter(scanner);
                                break;
                            
                            case 7:
                                seekerManager.generateReport();
                                Prompt.waitForEnter(scanner);
                                break;
                            case 0:
                                System.out.println("Returning to Main Menu...");
                                break;
                            default:
                                System.out.println("Invalid input.");
                        }
                    } while (employerMenuInput != 0);
                    break;

                case 3:
                    //matching menu
                    
                    JobMatchingEngine matchingEngine = new JobMatchingEngine(seekerManager, jobManager, interviewManager);
                    int matchingMenuInput;
                    do {
                        matchingUI.matchingMenu();
                        matchingMenuInput = getValidInteger(0,4);
                        switch (matchingMenuInput) {
                            case 1:
                                matchingEngine.evaluateJobApplications();
                                Prompt.waitForEnter(scanner);
                                break;
                            case 2:
                                matchingEngine.autoApproveTopApplicants();
                                Prompt.waitForEnter(scanner);
                                break;
                            case 3:
                                matchingEngine.manualJobApproval();
                                Prompt.waitForEnter(scanner);
                                break;
                            case 4:
                                matchingEngine.generateTopApplicantsReport();
                                Prompt.waitForEnter(scanner);
                                break;
                            case 0:
                                System.out.println("Returning to Main Menu...");
                                break;
                            default:
                                System.out.println("Invalid input.");
                        }
                    } while (matchingMenuInput != 0);
                    break;
                
                case 4:
                    int interviewMenuInput;
                    do {
                        InterviewUI.interviewMenu();
                        interviewMenuInput = getValidInteger(0,5);
                        switch (interviewMenuInput) {
                            case 1:
                                interviewManager.scheduleInterviewFromWaitingList();
                                Prompt.waitForEnter(scanner);
                                break;
                            case 2:
                                interviewManager.displayScheduledInterviews();
                                Prompt.waitForEnter(scanner);
                                break;
                            case 3:
                                interviewManager.updateInterviewResult(jobManager);
                                break;
                            case 4:
                                interviewManager.filterSuccessfulApplicants();
                                Prompt.waitForEnter(scanner);
                                break;
                            case 5:
                                interviewManager.displayUpcomingInterviewsReport();
                                Prompt.waitForEnter(scanner);
                                break;
                            case 0:
                                System.out.println("Returning to Main Menu...");
                                break;
                            default:
                                System.out.println("Invalid input.");
                        }
                    } while (interviewMenuInput != 0);
                    break;
                    

                case 0:
                    System.out.println("Exiting program. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid input.");
            }
        } while (mainMenuInput != 0);
    }
    
    public void jobList(JobManager jobManager){
        jobManager.displayJobs();
    }
}
