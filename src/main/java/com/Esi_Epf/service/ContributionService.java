package com.Esi_Epf.service;

import org.springframework.stereotype.Service;

import com.Esi_Epf.entity.Calculation;

@Service
public class ContributionService {
      public Calculation compute(double grossSalary,String name) {
    	    double esiThreshold=21000;
    	    double esiEmpRate=0.0075,esiEmpRateEmp=0.0325;
    	    double pfRate=0.12;
    	    double esiEmployee=grossSalary<=esiThreshold?grossSalary*esiEmpRate:0;
    	    double esiEmployer=grossSalary<=esiThreshold?grossSalary*esiEmpRateEmp:0;
    	    double pfEmployee=grossSalary*pfRate;
    	    double pfEmployer=grossSalary*pfRate;
    	    
    	    Calculation cal=new Calculation();
    	    cal.setEmployeeName(name);
    	    cal.setGrossSalary(grossSalary);
    	    cal.setEsiEmployee(esiEmployee);
    	    cal.setEsiEmployer(esiEmployer);
    	    cal.setEpfEmployee(pfEmployee);
    	    cal.setEpfEmployer(pfEmployer);
    	  return cal;
      }
}
