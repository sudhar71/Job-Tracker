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

	// ADD JOB
	public ResponseEntity<ResponseStructure<Job>> addJob(Job job) {
		User existingUser = userDAO.findById(job.getUser().getId());
		job.setUser(existingUser);
		Job savedJob = jobDAO.save(job);
		ResponseStructure<Job> rs = new ResponseStructure<>();
		rs.setStatusCode(HttpStatus.CREATED.value());
		rs.setMessage("Job Added Successfully");
		rs.setData(savedJob);
		return new ResponseEntity<>(rs, HttpStatus.CREATED);
	}

	// GET ALL JOBS
	public ResponseEntity<ResponseStructure<List<Job>>> getAllJobs() {
		List<Job> jobs = jobDAO.findAll();
		for (Job job : jobs) {
			if (job.getStatus().equals("APPLIED") && job.getAppliedDate().isBefore(LocalDate.now().minusDays(7))) {
				job.setStatus("FOLLOW_UP_PENDING");
				jobDAO.save(job);
			}
		}
		ResponseStructure<List<Job>> rs = new ResponseStructure<>();
		rs.setStatusCode(HttpStatus.OK.value());
		rs.setMessage("All Jobs Fetched");
		rs.setData(jobs);
		return new ResponseEntity<>(rs, HttpStatus.OK);
	}

	// GET JOB BY ID
	public ResponseEntity<ResponseStructure<Job>> getJobById(Long id) {
		Job existingJob = jobDAO.findById(id);
		ResponseStructure<Job> rs = new ResponseStructure<>();
		rs.setStatusCode(HttpStatus.OK.value());
		rs.setMessage("Job Found");
		rs.setData(existingJob);
		return new ResponseEntity<>(rs, HttpStatus.OK);
	}

	// UPDATE JOB
	public ResponseEntity<ResponseStructure<Job>> updateJob(Long id, Job updatedJob) {
		Job existingJob = jobDAO.findById(id);
		existingJob.setCompany(updatedJob.getCompany());
		existingJob.setRole(updatedJob.getRole());
		existingJob.setJobDescription(updatedJob.getJobDescription());
		existingJob.setRequiredSkills(updatedJob.getRequiredSkills());
		existingJob.setStatus(updatedJob.getStatus());
		existingJob.setAppliedDate(updatedJob.getAppliedDate());
		Job savedJob = jobDAO.save(existingJob);
		ResponseStructure<Job> rs = new ResponseStructure<>();
		rs.setStatusCode(HttpStatus.OK.value());
		rs.setMessage("Job Updated Successfully");
		rs.setData(savedJob);
		return new ResponseEntity<>(rs, HttpStatus.OK);
	}

	// DELETE JOB
	public ResponseEntity<ResponseStructure<String>> deleteJob(Long id) {
		jobDAO.deleteById(id);
		ResponseStructure<String> rs = new ResponseStructure<>();
		rs.setStatusCode(HttpStatus.OK.value());
		rs.setMessage("Job Deleted Successfully");
		rs.setData("Deleted");
		return new ResponseEntity<>(rs, HttpStatus.OK);
	}

	// FILTER BY STATUS
	public ResponseEntity<ResponseStructure<List<Job>>> getJobsByStatus(String status) {
		List<Job> jobs = jobDAO.findByStatus(status);
		ResponseStructure<List<Job>> rs = new ResponseStructure<>();
		rs.setStatusCode(HttpStatus.OK.value());
		rs.setMessage("Jobs Found");
		rs.setData(jobs);
		return new ResponseEntity<>(rs, HttpStatus.OK);
	}

	public ResponseEntity<ResponseStructure<List<Job>>> getUpcomingDeadlines() {

		List<Job> jobs = jobDAO.findByDeadlineBefore(LocalDate.now().plusDays(2));

		ResponseStructure<List<Job>> rs = new ResponseStructure<>();

		rs.setStatusCode(HttpStatus.OK.value());
		rs.setMessage("Upcoming Deadlines Found");
		rs.setData(jobs);

		return new ResponseEntity<>(rs, HttpStatus.OK);
	}
}