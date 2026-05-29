package com.example.demo.dto;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JobDTO {
	
    private Long id;
    private String company;
    private String role;
    private String status;
    private LocalDate appliedDate;

    // Instead of full user object
    private String userName;
}