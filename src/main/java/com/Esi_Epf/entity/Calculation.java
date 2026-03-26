package com.Esi_Epf.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
@Entity
@Data
public class Calculation {
	@Id @GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String employeeName;
	private double grossSalary;
	private double esiEmployee,esiEmployer;
    private double epfEmployee,epfEmployer;
    private LocalDateTime calculateAt=LocalDateTime.now();
}
