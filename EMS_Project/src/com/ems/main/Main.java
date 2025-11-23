package com.ems.main;

import com.ems.models.Employee;
import com.ems.models.Manager;
import com.ems.services.employeePayServices;

public class Main {
	public static void main(String[] args) {
		
		Employee emp;
		
		emp = new Manager("Arun", "IT", "HR Manager", 35000);
		emp.showEmployeeDetails();
		emp.accessSalry();
		
		employeePayServices s = new employeePayServices();
		s.processSalary(emp);
		
		emp = new Manager("Balu", "Finance", "Manager", 40000);
		emp.showEmployeeDetails();
		emp.accessSalry();
		
		s.processSalary(emp);
		
		
		
	}

}
