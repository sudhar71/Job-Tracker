package com.example.demo.entity;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Job {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String company;
	private String role;

	@Column(length=2000)
	private String jobDescription;
	private String requiredSkills;
	private String status;
	@CreationTimestamp
	private LocalDate appliedDate;
	@UpdateTimestamp
	private LocalDate lastUpdated;
	private LocalDate deadline;
	
	@ManyToOne
	@JoinColumn(name="user_id")
	private User user;

}
