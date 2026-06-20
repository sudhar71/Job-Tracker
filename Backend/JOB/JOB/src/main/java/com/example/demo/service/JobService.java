package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.Dao.JobDao;
import com.example.demo.Dao.UserDao;
import com.example.demo.entity.Job;
import com.example.demo.entity.User;
import com.example.demo.util.ResponseStructure;

@Service
public class JobService {

    @Autowired
    private JobDao jobDAO;

    @Autowired
    private UserDao userDAO;

    //ADD JOB
    public ResponseEntity<ResponseStructure<Job>> addJob(Job job) {
        User existingUser = userDAO.findById(job.getUser().getId());
        if (existingUser == null) {
            throw new RuntimeException("User not found with id: " + job.getUser().getId());
        }
        job.setUser(existingUser);
        Job savedJob = jobDAO.save(job);
        return ResponseStructure.build(HttpStatus.CREATED, "Job Added Successfully", savedJob);
    }

    //GET ALL JOBS
    public ResponseEntity<ResponseStructure<List<Job>>> getAllJobs() {
        List<Job> jobs = jobDAO.findAll();
        if (jobs.isEmpty()) {
            throw new RuntimeException("No jobs found");
        }
        for (Job job : jobs) {
            if (job.getStatus().equals("APPLIED") && job.getAppliedDate().isBefore(LocalDate.now().minusDays(7))) {
                job.setStatus("FOLLOW_UP_PENDING");
                jobDAO.save(job);
            }
        }
        return ResponseStructure.build(HttpStatus.OK, "All Jobs Fetched", jobs);
    }

    //GET JOB BY ID
    public ResponseEntity<ResponseStructure<Job>> getJobById(Long id) {
        Job existingJob = jobDAO.findById(id);
        if (existingJob == null) {
            throw new RuntimeException("Job not found with id: " + id);
        }
        return ResponseStructure.build(HttpStatus.OK, "Job Found", existingJob);
    }

    //UPDATE JOB
    public ResponseEntity<ResponseStructure<Job>> updateJob(Long id, Job updatedJob) {
        Job existingJob = jobDAO.findById(id);
        if (existingJob == null) {
            throw new RuntimeException("Job not found with id: " + id);
        }
        existingJob.setCompany(updatedJob.getCompany());
        existingJob.setRole(updatedJob.getRole());
        existingJob.setJobDescription(updatedJob.getJobDescription());
        existingJob.setRequiredSkills(updatedJob.getRequiredSkills());
        existingJob.setStatus(updatedJob.getStatus());
        existingJob.setAppliedDate(updatedJob.getAppliedDate());
        Job savedJob = jobDAO.save(existingJob);
        return ResponseStructure.build(HttpStatus.OK, "Job Updated Successfully", savedJob);
    }

    //DELETE JOB
    public ResponseEntity<ResponseStructure<String>> deleteJob(Long id) {
        Job existingJob = jobDAO.findById(id);
        if (existingJob == null) {
            throw new RuntimeException("Job not found with id: " + id);
        }
        jobDAO.deleteById(id);
        return ResponseStructure.build(HttpStatus.OK, "Job Deleted Successfully", "Deleted");
    }

    //FILTER BY STATUS
    public ResponseEntity<ResponseStructure<List<Job>>> getJobsByStatus(String status) {
        List<Job> jobs = jobDAO.findByStatus(status);
        if (jobs.isEmpty()) {
            throw new RuntimeException("No jobs found with status: " + status);
        }
        return ResponseStructure.build(HttpStatus.OK, "Jobs Found", jobs);
    }

    //UPCOMING DEADLINES
    public ResponseEntity<ResponseStructure<List<Job>>> getUpcomingDeadlines() {
        List<Job> jobs = jobDAO.findByDeadlineBefore(LocalDate.now().plusDays(2));
        if (jobs.isEmpty()) {
            throw new RuntimeException("No upcoming deadlines found");
        }
        return ResponseStructure.build(HttpStatus.OK, "Upcoming Deadlines Found", jobs);
    }
}