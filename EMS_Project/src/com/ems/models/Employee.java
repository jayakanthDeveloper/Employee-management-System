package com.ems.models;

public class Employee {
	
	public String name;
	protected String department;
	String role;
	private double salary;
	
	public Employee(String name, String department, String role, double salary) {
		this.name = name;
		this.department = department;
		this.role = role;
		this.salary = salary;
	}
	
	

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}



	public void showEmployeeDetails() {
		System.out.println("Employee name : " + name);
		System.out.println("Employee department : " + department);
		System.out.println("Employee role : " + role);
	}
	
	private void showSalary() {
		System.out.println("Employee salary : " + salary);
	}
	
	public void accessSalry() {
		showSalary();
	}
	
	

}
