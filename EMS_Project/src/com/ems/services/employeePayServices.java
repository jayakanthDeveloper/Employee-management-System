package com.ems.services;

import com.ems.models.Employee;
import com.ems.repository.payRollServices;

public class employeePayServices implements payRollServices {

	double hra = 0.30;
	double ta = 0.15;
	double da = 0.25;
	double tax = 0.20;
	double pf = 0.05;
	
	
	@Override
	public void processSalary(Employee emp) {

		double earnings = emp.getSalary() + emp.getSalary()*hra + emp.getSalary()*ta + emp.getSalary()*da;
		double dedection = emp.getSalary()*tax + emp.getSalary()*pf;
		System.out.println("Processed salary : " + (earnings-dedection));
	}


}
