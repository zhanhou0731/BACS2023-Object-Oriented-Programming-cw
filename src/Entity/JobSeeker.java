/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entity;

import ADT.ArrayList;
import ADT.SortedLinkedList;

public class JobSeeker {   
    private String studentID;
    private String name;
    private int age;
    private String location;
    private String desiredJobType;
    private ArrayList<Skill> skills;
    private SortedLinkedList<Jobs> jobsApplied;

    public JobSeeker(String studentID,String name, int age, String location, String desiredJobType) {
        this.studentID = studentID;
        this.name = name;
        this.age = age;
        this.location = location;
        this.desiredJobType = desiredJobType;
        this.jobsApplied = new SortedLinkedList<>();
        this.skills = new ArrayList<>();

    }
        
    public JobSeeker(String studentID, String name, int age, String location, String desiredJobType, ArrayList<Skill> skills) {
        this.studentID = studentID;
        this.name = name;
        this.age = age;
        this.location = location;
        this.desiredJobType = desiredJobType;
        this.skills = skills;
        this.jobsApplied = new SortedLinkedList<>();
    }
    
    public JobSeeker(String studentID, String name, int age, String location, String desiredJobType, ArrayList<Skill> skills, SortedLinkedList<Jobs> jobsApplied) {
        this.studentID = studentID;
        this.name = name;
        this.age = age;
        this.location = location;
        this.desiredJobType = desiredJobType;
        this.skills = skills;
        this.jobsApplied = jobsApplied;
    }

    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setDesiredJobType(String desiredJobType) {
        this.desiredJobType = desiredJobType;
    }

    public void setSkills(ArrayList<Skill> skills) {
        this.skills = skills;
    }

    public void setJobsApplied(SortedLinkedList<Jobs> JobsApplied) {
        this.jobsApplied = JobsApplied;
    }
    
    public void addJobApplied(Jobs job) {
        Jobs jobCopy = new Jobs(job); // Use copy constructor
        jobsApplied.add(jobCopy);
    }

    public void addSkill(Skill skill) {
        skills.add(skill);
    }
    
    public void removeSkill(int index) {
        skills.remove(index);
    }

    @Override
    public String toString() {
        return name;
    }

    
    public void displaySkills() {
        for (int i = 0; i < skills.getNumberOfEntries(); i++) {
            System.out.println("\t" + (i + 1) + ". " + skills.getEntry(i+1));
        }
    }
    
    public String getStudentID() {
        return studentID;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getLocation() {
        return location;
    }

    public String getDesiredJobType() {
        return desiredJobType;
    }

    public ArrayList<Skill> getSkills() {
        return skills;
    }

    public SortedLinkedList<Jobs> getJobsApplied() {
        return jobsApplied;
    }  
    
    public void displayJobsApplied() {
        if (jobsApplied.isEmpty()) {
            System.out.println("\tNo jobs have been applied for yet.");
        } else {
            for (int i = 0; i < jobsApplied.getNumberOfEntries(); i++) {
                Jobs job = jobsApplied.getEntry(i + 1); // 1-based indexing
                String status = job.getStatus();
                String statusDisplay = "";
                if (status != null) {
                    switch (status.toLowerCase()) {
                        case "pending":
                            statusDisplay = " (Pending)";
                            break;
                        case "rejected":
                            statusDisplay = " (Rejected)";
                            break;
                        case "passed":
                        case "accepted": // in case you use "accepted" or "passed"
                            statusDisplay = " (Passed)";
                            break;
                    }
                }

                System.out.println("\t" + (i + 1) + ". " + job.getJobTitle() + " at " + job.getCompany() + statusDisplay);
            }
            
        }
    }
}

