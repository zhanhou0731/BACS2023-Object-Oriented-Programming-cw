package DAO;
import ADT.ArrayList;
import Control.JobManager;
import Control.JobSeekerManager;
import Entity.JobSeeker;
import Entity.Jobs;
import Entity.Skill;

public class Initializer {
    
    public static void loadJobSeekers(JobSeekerManager seekerManager, JobManager jobManager){
        //demo data

        //Jobseeker 1
        ArrayList<Skill> skills1 = new ArrayList<>();
        skills1.add(new Skill("Java", Skill.EXPERT));
        skills1.add(new Skill("Spring Framework", Skill.INTERMEDIATE));
        skills1.add(new Skill("SQL", Skill.INTERMEDIATE));
        JobSeeker seeker1 = new JobSeeker("S101", "Alice", 25, "Kuala Lumpur", "Software Developer", skills1);
            seekerManager.addPreviousJobSeeker(seeker1); 

        //Jobseeker 2
        ArrayList<Skill> skills2 = new ArrayList<>();
        skills2.add(new Skill("Python", Skill.EXPERT));
        skills2.add(new Skill("Machine Learning", Skill.EXPERT));
        skills2.add(new Skill("Data Analysis", Skill.INTERMEDIATE));
        JobSeeker seeker2 = new JobSeeker("S102", "Bob", 23, "Penang", "Data Scientist", skills2);
        seekerManager.addPreviousJobSeeker(seeker2);    
        
        //Jobseeker 3
        ArrayList<Skill> skills3 = new ArrayList<>();
        skills3.add(new Skill("JavaScript", Skill.EXPERT));
        skills3.add(new Skill("React", Skill.INTERMEDIATE));
        skills3.add(new Skill("CSS", Skill.EXPERT));
        JobSeeker seeker3 = new JobSeeker("S103", "Charlie", 22, "Melaka", "Front-End Developer", skills3);
        seekerManager.addPreviousJobSeeker(seeker3);   
       
        // Jobseeker 4
        ArrayList<Skill> skills4 = new ArrayList<>();
        skills4.add(new Skill("Java", Skill.INTERMEDIATE));
        skills4.add(new Skill("Python", Skill.INTERMEDIATE));
        skills4.add(new Skill("Git", Skill.INTERMEDIATE));
        JobSeeker seeker4 = new JobSeeker("S104", "Diana", 24, "Kuala Lumpur", "Software Developer", skills4);
        seekerManager.addPreviousJobSeeker(seeker4);
        
        // Jobseeker 5
        ArrayList<Skill> skills5 = new ArrayList<>();
            skills5.add(new Skill("Linux Administration", Skill.EXPERT));
            skills5.add(new Skill("Shell Scripting", Skill.INTERMEDIATE));
            JobSeeker seeker5 = new JobSeeker("S105", "Ethan", 21, "Kuala Lumpur", "DevOps Engineer", skills5);
            seekerManager.addPreviousJobSeeker(seeker5);

        // Jobseeker 6
        ArrayList<Skill> skills6 = new ArrayList<>();
            skills6.add(new Skill("Photoshop", Skill.EXPERT));
            skills6.add(new Skill("Illustrator", Skill.EXPERT));
            skills6.add(new Skill("UI/UX Design", Skill.INTERMEDIATE));
            JobSeeker seeker6 = new JobSeeker("S106", "Farah", 25, "Negeri Sembilan", "Graphic Designer", skills6);
            seekerManager.addPreviousJobSeeker(seeker6);

        // Jobseeker 7
        ArrayList<Skill> skills7 = new ArrayList<>();
        skills7.add(new Skill("Python", Skill.EXPERT));
        skills7.add(new Skill("Pandas", Skill.EXPERT));
        skills7.add(new Skill("Data Visualization", Skill.INTERMEDIATE));
        JobSeeker seeker7 = new JobSeeker("S107", "Ganesh", 26, "Penang", "Data Scientist", skills7);
        seekerManager.addPreviousJobSeeker(seeker7);
        
        // Jobseeker 8
        ArrayList<Skill> skills8 = new ArrayList<>();
            skills8.add(new Skill("Customer Service", Skill.EXPERT));
            skills8.add(new Skill("Conflict Resolution", Skill.INTERMEDIATE));
            JobSeeker seeker8 = new JobSeeker("S108", "Hannah", 29, "Melaka", "Customer Support Specialist", skills8);
            seekerManager.addPreviousJobSeeker(seeker8);

        // Jobseeker 9
        ArrayList<Skill> skills9 = new ArrayList<>();
            skills9.add(new Skill("C#", Skill.INTERMEDIATE));
            skills9.add(new Skill(".NET Framework", Skill.EXPERT));
            JobSeeker seeker9 = new JobSeeker("S109", "Ivan", 21, "Kedah", "Backend Developer", skills9);
            seekerManager.addPreviousJobSeeker(seeker9);

        // Jobseeker 10
        ArrayList<Skill> skills10 = new ArrayList<>();
            skills10.add(new Skill("Project Management", Skill.EXPERT));
            skills10.add(new Skill("Agile Methodology", Skill.INTERMEDIATE));
            JobSeeker seeker10 = new JobSeeker("S110", "Jasmine", 19, "Kuala Lumpur", "Project Manager", skills10);
            seekerManager.addPreviousJobSeeker(seeker10);
        
        ArrayList<Skill> skills11 = new ArrayList<>();
        skills11.add(new Skill("Android", Skill.EXPERT));
        skills11.add(new Skill("Kotlin", Skill.INTERMEDIATE));
        skills11.add(new Skill("Mobile UI", Skill.INTERMEDIATE));
        JobSeeker seeker11 = new JobSeeker("S111", "Kevin", 20, "Kuala Lumpur", "Mobile Developer", skills11);
            seekerManager.addPreviousJobSeeker(seeker11);

        // Jobseeker 12
        ArrayList<Skill> skills12 = new ArrayList<>();
            skills12.add(new Skill("Network Security", Skill.EXPERT));
            skills12.add(new Skill("Ethical Hacking", Skill.INTERMEDIATE));
            JobSeeker seeker12 = new JobSeeker("S112", "Linda", 29, "Penang", "Cybersecurity Specialist", skills12);
            seekerManager.addPreviousJobSeeker(seeker12);

        // Jobseeker 13
        ArrayList<Skill> skills13 = new ArrayList<>();
            skills13.add(new Skill("Content Writing", Skill.EXPERT));
            skills13.add(new Skill("SEO", Skill.INTERMEDIATE));
            JobSeeker seeker13 = new JobSeeker("S113", "Mike", 27, "Johor", "Content Marketer", skills13);
            seekerManager.addPreviousJobSeeker(seeker13);

        // Jobseeker 14
        ArrayList<Skill> skills14 = new ArrayList<>();
            skills14.add(new Skill("Cloud Computing", Skill.EXPERT));
            skills14.add(new Skill("AWS", Skill.INTERMEDIATE));
            JobSeeker seeker14 = new JobSeeker("S114", "Nina", 31, "Selangor", "Cloud Architect", skills14);
            seekerManager.addPreviousJobSeeker(seeker14);

        // Jobseeker 15
        ArrayList<Skill> skills15 = new ArrayList<>();
            skills15.add(new Skill("iOS Development", Skill.EXPERT));
            skills15.add(new Skill("Swift", Skill.INTERMEDIATE));
            JobSeeker seeker15 = new JobSeeker("S115", "Oscar", 24, "Kuala Lumpur", "iOS Developer", skills15);
            seekerManager.addPreviousJobSeeker(seeker15);

        // Jobseeker 16
        ArrayList<Skill> skills16 = new ArrayList<>();
            skills16.add(new Skill("Digital Marketing", Skill.EXPERT));
            skills16.add(new Skill("Social Media", Skill.INTERMEDIATE));
            JobSeeker seeker16 = new JobSeeker("S116", "Patricia", 23, "Penang", "Digital Marketer", skills16);
            seekerManager.addPreviousJobSeeker(seeker16);

        // Jobseeker 17
        ArrayList<Skill> skills17 = new ArrayList<>();
            skills17.add(new Skill("Blockchain", Skill.EXPERT));
            skills17.add(new Skill("Solidity", Skill.INTERMEDIATE));
            JobSeeker seeker17 = new JobSeeker("S117", "Quentin", 22, "Johor", "Blockchain Developer", skills17);
            seekerManager.addPreviousJobSeeker(seeker17);

        // Jobseeker 18
        ArrayList<Skill> skills18 = new ArrayList<>();
            skills18.add(new Skill("Data Analysis", Skill.EXPERT));
            skills18.add(new Skill("Excel", Skill.INTERMEDIATE));
            JobSeeker seeker18 = new JobSeeker("S118", "Rachel", 25, "Selangor", "Business Analyst", skills18);
            seekerManager.addPreviousJobSeeker(seeker18);

        // Jobseeker 19
        ArrayList<Skill> skills19 = new ArrayList<>();
            skills19.add(new Skill("Game Development", Skill.EXPERT));
            skills19.add(new Skill("Unity", Skill.INTERMEDIATE));
            JobSeeker seeker19 = new JobSeeker("S119", "Steve", 29, "Kuala Lumpur", "Game Developer", skills19);
            seekerManager.addPreviousJobSeeker(seeker19);

        // Jobseeker 20
        ArrayList<Skill> skills20 = new ArrayList<>();
            skills20.add(new Skill("DevOps", Skill.EXPERT));
            skills20.add(new Skill("Docker", Skill.INTERMEDIATE));
            JobSeeker seeker20 = new JobSeeker("S120", "Tina", 33, "Penang", "DevOps Engineer", skills20);
            seekerManager.addPreviousJobSeeker(seeker20);
    }
    
    public static void loadJobs(JobManager jobManager, JobSeekerManager seekerManager) {
        // Job 1: Software Developer
        ArrayList<Skill> job1Skills = new ArrayList<>();
        job1Skills.add(new Skill("Java", Skill.EXPERT));
        job1Skills.add(new Skill("Spring Framework", Skill.INTERMEDIATE));
        Jobs job1 = new Jobs("J001","Software Developer", "Tech Innovations", "Kuala Lumpur", 1500, "Available", job1Skills, new ArrayList<>());
        jobManager.addJob(job1);

        // Job 2: Data Scientist
        ArrayList<Skill> job2Skills = new ArrayList<>();
        job2Skills.add(new Skill("Python", Skill.EXPERT));
        job2Skills.add(new Skill("Machine Learning", Skill.EXPERT));
        Jobs job2 = new Jobs("J002","Data Scientist", "AI Solutions", "Penang", 1200, "Available", job2Skills, new ArrayList<>());
        jobManager.addJob(job2);

        // Job 3: Front-End Developer
        ArrayList<Skill> job3Skills = new ArrayList<>();
        job3Skills.add(new Skill("JavaScript", Skill.EXPERT));
        job3Skills.add(new Skill("React", Skill.INTERMEDIATE));
        Jobs job3 = new Jobs("J003","Front-End Developer", "Web Creators", "Melaka", 1300, "Available", job3Skills, new ArrayList<>());
        jobManager.addJob(job3);

        // Job 4: Full Stack Developer
        ArrayList<Skill> skillsForJob4 = new ArrayList<>();
        skillsForJob4.add(new Skill("JavaScript", Skill.EXPERT));
        skillsForJob4.add(new Skill("Node.js", Skill.INTERMEDIATE));
        skillsForJob4.add(new Skill("React", Skill.INTERMEDIATE));
        Jobs job4 = new Jobs("J004","Full Stack Developer", "Creative Solutions", "Johor Bahru", 1000, "Available", skillsForJob4, new ArrayList<>());
        jobManager.addJob(job4);

        // Job 5: Web Designer
        ArrayList<Skill> skillsForJob5 = new ArrayList<>();
        skillsForJob5.add(new Skill("HTML", Skill.EXPERT));
        skillsForJob5.add(new Skill("CSS", Skill.EXPERT));
        skillsForJob5.add(new Skill("JavaScript", Skill.INTERMEDIATE));
        Jobs job5 = new Jobs("J005","Web Designer", "Design Hub", "Kuala Lumpur", 1400, "Available", skillsForJob5, new ArrayList<>());
        jobManager.addJob(job5);
        
        // Job 6: Mobile Developer
        ArrayList<Skill> job6Skills = new ArrayList<>();
        job6Skills.add(new Skill("Android", Skill.EXPERT));
        job6Skills.add(new Skill("Kotlin", Skill.INTERMEDIATE));
        Jobs job6 = new Jobs("J006","Mobile Developer", "App Masters", "Kuala Lumpur", 1500, "Available", job6Skills, new ArrayList<>());
        jobManager.addJob(job6);

        // Job 7: Cybersecurity Specialist
        ArrayList<Skill> skillsForJob7 = new ArrayList<>();
        skillsForJob7.add(new Skill("Network Security", Skill.EXPERT));
        skillsForJob7.add(new Skill("Ethical Hacking", Skill.INTERMEDIATE));
        Jobs job7 = new Jobs("J007","Cybersecurity Specialist", "Secure Systems", "Penang", 800, "Available", skillsForJob7, new ArrayList<>());
        jobManager.addJob(job7);

        // Job 8: Content Marketer
        ArrayList<Skill> skillsForJob8 = new ArrayList<>();
        skillsForJob8.add(new Skill("Content Writing", Skill.EXPERT));
        skillsForJob8.add(new Skill("SEO", Skill.INTERMEDIATE));
        Jobs job8 = new Jobs("J008","Content Marketer", "Digital Media", "Johor", 1300, "Available", skillsForJob8, new ArrayList<>());
        jobManager.addJob(job8);

        // Job 9: Cloud Architect
        ArrayList<Skill> skillsForJob9 = new ArrayList<>();
        skillsForJob9.add(new Skill("AWS", Skill.EXPERT));
        skillsForJob9.add(new Skill("Cloud Computing", Skill.INTERMEDIATE));
        Jobs job9 = new Jobs("J009","Cloud Architect", "Cloud Solutions", "Kuala Lumpur", 700, "Available", skillsForJob9, new ArrayList<>());
        jobManager.addJob(job9);

        // Job 10: Digital Marketer
        ArrayList<Skill> skillsForJob10 = new ArrayList<>();
        skillsForJob10.add(new Skill("Social Media", Skill.EXPERT));
        skillsForJob10.add(new Skill("Digital Marketing", Skill.INTERMEDIATE));
        Jobs job10 = new Jobs("J010","Digital Marketer", "Marketing Pros", "Kuala Lumpur", 1200, "Available", skillsForJob10, new ArrayList<>());
        jobManager.addJob(job10);
        
        // After loading all initial jobs, update the nextJobId
        jobManager.updateNextJobId();
        
        addApplication(jobManager, seekerManager, 1, 1); // Job 1 -> Alice
        addApplication(jobManager, seekerManager, 1, 4); // Job 1 -> Diana
        
        addApplication(jobManager, seekerManager, 2, 2); // Job 2 -> Bob
        addApplication(jobManager, seekerManager, 2, 7);
        
        addApplication(jobManager, seekerManager, 3, 3); // Job 3 -> Charlie
        addApplication(jobManager, seekerManager, 3, 2); // Job 3 -> Bob
        addApplication(jobManager, seekerManager, 3, 10); // Job 3 -> Jasmine
        
        addApplication(jobManager, seekerManager, 4, 5);
        addApplication(jobManager, seekerManager, 4, 6);
        addApplication(jobManager, seekerManager, 4, 3);
        addApplication(jobManager, seekerManager, 4, 2);
        addApplication(jobManager, seekerManager, 4, 8);
        
        addApplication(jobManager, seekerManager, 5, 6);
        addApplication(jobManager, seekerManager, 5, 7);
        
        addApplication(jobManager, seekerManager, 6, 11); // Job 6 -> Kevin (Mobile Dev)
        addApplication(jobManager, seekerManager, 6, 15); // Job 6 -> Oscar
        
        addApplication(jobManager, seekerManager, 7, 12);
        
        addApplication(jobManager, seekerManager, 8, 13);
        addApplication(jobManager, seekerManager, 8, 16);
        
        addApplication(jobManager, seekerManager, 9, 14);
        addApplication(jobManager, seekerManager, 9, 20);
        
        addApplication(jobManager, seekerManager, 10, 16);
        addApplication(jobManager, seekerManager, 10, 13);
        
    }
    
    private static void addApplication(JobManager jobManager, JobSeekerManager seekerManager, 
                                     int jobIndex, int seekerIndex) {
        Jobs job = jobManager.getJob(jobIndex);
        JobSeeker seeker = seekerManager.getJobSeeker(seekerIndex);
        
        if (job != null && seeker != null) {
            job.addJobSeeker(seeker);  // Add seeker to job's applicants
            seeker.addJobApplied(job); // Add job to seeker's applications
        }
    }
}
