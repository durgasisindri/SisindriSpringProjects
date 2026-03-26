package com.Esi_Epf.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.Esi_Epf.dto.SalaryRequest;
import com.Esi_Epf.entity.Calculation;
import com.Esi_Epf.repository.CalculationRepository;
import com.Esi_Epf.service.ContributionService;

import jakarta.validation.Valid;

@Controller
public class CalculateController {
	@Autowired
	private ContributionService service;
	@Autowired
	private CalculationRepository repo;
	
	@GetMapping("/")
	public String home(Model model) {
		model.addAttribute("request", new SalaryRequest());
		return "calculator";
	}
     
	@PostMapping("/calculate")
	public String calculate(@Valid @ModelAttribute SalaryRequest request, Model model) {
		Calculation result=service.compute(request.getGrossSalary(),request.getName());
		repo.save(result);
		model.addAttribute("result",result);
		return "result";
	}
	
	@GetMapping("/history")
	public String history(Model model) {
		model.addAttribute("history", repo.findAll());
		return "history";
	}
}
