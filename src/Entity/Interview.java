package Entity;

import java.time.LocalDate;
import java.time.LocalTime;

public class Interview {
    private String interviewID;
    private Jobs job;
    private JobSeeker jobSeeker;
    private LocalDate date;
    private LocalTime time;
    private String result; // Pending, Passed, Failed
    private static int idCounter = 1;

    public Interview(Jobs job, JobSeeker jobSeeker, LocalDate date, LocalTime time) {
        this.interviewID = generateID();
        this.job = job;
        this.jobSeeker = jobSeeker;
        this.date = date;
        this.time = time;
        this.result = "Pending";
    }

    private String generateID() {
        return String.format("IV%03d", idCounter++);
    }

    // Getters and setters
    public String getInterviewID() {
        return interviewID;
    }

    public Jobs getJob() {
        return job;
    }

    public JobSeeker getJobSeeker() {
        return jobSeeker;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    @Override
    public String toString() {
        return String.format("%s | %s | %s | %s | %s | %s",
                interviewID, job.getJobTitle(), jobSeeker.getName(), 
                date, time, result);
    }
}