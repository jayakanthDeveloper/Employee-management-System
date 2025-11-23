package com.ems.models;

public class Manager extends Employee {
	
	public Manager(String name, String department, String role, double salary) {
		super(name,department,role,salary);
	}
	
	public void managerAccess() {
		System.out.println("Manager Access..");
		System.out.println("Name : " + name);
		System.out.println("Department : " + department);
		System.out.println("Role : " + role);
	}

}
