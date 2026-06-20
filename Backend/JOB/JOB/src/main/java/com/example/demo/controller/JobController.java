package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Job;
import com.example.demo.service.JobService;
import com.example.demo.util.ResponseStructure;

@RestController
@RequestMapping("/jobs")
@CrossOrigin(origins = "http://localhost:5173")
public class JobController {

	@Autowired
	private JobService jobService;

	//add
	@PostMapping
	public ResponseEntity<ResponseStructure<Job>> addJob(@RequestBody Job job) {
		return jobService.addJob(job);
	}

	//get
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Job>>> getAllJobs() {
		return jobService.getAllJobs();
	}

	//get by id
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Job>> getJobById(@PathVariable Long id) {
		return jobService.getJobById(id);
	}

	//update
	@PutMapping("/{id}")
	public ResponseEntity<ResponseStructure<Job>> updateJob(@PathVariable Long id, @RequestBody Job job) {
		return jobService.updateJob(id, job);
	}

	//delete
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteJob(@PathVariable Long id) {
		return jobService.deleteJob(id);
	}

	//by status
	@GetMapping("/status/{status}")
	public ResponseEntity<ResponseStructure<List<Job>>> getJobsByStatus(@PathVariable String status) {
		return jobService.getJobsByStatus(status);
	}

	@GetMapping("/upcoming-deadlines")
	public ResponseEntity<ResponseStructure<List<Job>>> getUpcomingDeadlines() {

		return jobService.getUpcomingDeadlines();
	}
}