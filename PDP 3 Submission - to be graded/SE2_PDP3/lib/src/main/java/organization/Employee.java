package organization;

import java.util.UUID;

import helpers.EJobPosition;

public class Employee implements OrganizationComponent{
	private String name;
	private EJobPosition jobPosition;
	private UUID employeeID;
	private double salary;
	
	public Employee(String employeeName, EJobPosition jobTitle, double employeeSalary) {
		name = employeeName;
		jobPosition = jobTitle;
		employeeID = UUID.randomUUID();
		salary = employeeSalary;
	}

	@Override
	public void add(OrganizationComponent component) {
		throw new UnsupportedOperationException("Cannot add to an Employee!");
	}

	@Override
	public void remove(OrganizationComponent component) {
		throw new UnsupportedOperationException("Cannot remove from an Employee!");
		
	}

	@Override
	public OrganizationComponent getOrganizationComponent(int componentIndex) {
		throw new UnsupportedOperationException("Cannot get component from an Employee!");
	}

	@Override
	public String getName() {
		return name;
	}

	public EJobPosition getJobPosition() {
		return jobPosition;
	}

	public UUID getEmployeeID() {
		return employeeID;
	}

	public double getSalary() {
		return salary;
	}
	
	 
	
	
}
