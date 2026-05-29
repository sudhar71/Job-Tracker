package com.example.demo.Dao;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Job;
import com.example.demo.repository.JobRepository;

@Repository
public class JobDao {

	@Autowired
	private JobRepository jobRepository;

	// SAVE
	public Job save(Job job) {
		return jobRepository.save(job);
	}

	// FIND ALL
	public List<Job> findAll() {
		return jobRepository.findAll();
	}

	// FIND BY ID
	public Job findById(Long id) {
		return jobRepository.findById(id).orElse(null);
	}

	// DELETE
	public void deleteById(Long id) {
		jobRepository.deleteById(id);
	}

	// FILTER BY STATUS
	public List<Job> findByStatus(String status) {
		return jobRepository.findByStatus(status);
	}

	public List<Job> findByDeadlineBefore(LocalDate date) {
		return jobRepository.findByDeadlineBefore(date);
	}
}