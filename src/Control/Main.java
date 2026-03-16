package Control;

import Boundary.UIFunctions;
import DAO.Initializer;

public class Main {
    public static void main(String[] args) {
        JobSeekerManager jobSeekerManager = new JobSeekerManager();
        JobManager jobManager = new JobManager();
        
        Initializer.loadJobSeekers(jobSeekerManager, jobManager);
        Initializer.loadJobs(jobManager, jobSeekerManager);
        
        UIFunctions uiFunctions = new UIFunctions();
        uiFunctions.runInterface(jobSeekerManager, jobManager);
        
        
      }
}
