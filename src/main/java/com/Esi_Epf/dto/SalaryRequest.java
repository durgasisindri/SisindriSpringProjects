package com.Esi_Epf.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SalaryRequest {
	@NotBlank(message = "Name required")
     private String name;
	@DecimalMin(value="0.0",message = "Salary must be positive")
	private double grossSalary;
}
