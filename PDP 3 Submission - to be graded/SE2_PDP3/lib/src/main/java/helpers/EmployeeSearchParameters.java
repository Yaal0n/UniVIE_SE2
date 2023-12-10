package helpers;

import java.util.Optional;
import java.util.UUID;

import Exceptions.SearchParameterNonExistentException;

public class EmployeeSearchParameters {
	private ESearchParameters parameter;
	private Optional<String> employeeName;
	private Optional<UUID> employeeID;
	private Optional<EJobPosition> jobPosition;
	private Optional<Double> salaryLowerLimit;
	private Optional<Double> salaryUpperLimit;
	
	public ESearchParameters getParameter() {
		return parameter;
	}
	
	public void setParameter() {
		if(employeeName.isPresent()) {
			parameter = ESearchParameters.Name;
		}
		
		if(employeeID.isPresent()) {
			parameter = ESearchParameters.EmployeeID;
		}
		
		if(jobPosition.isPresent()) {
			parameter = ESearchParameters.JobPosition;
		}
		
		if(salaryLowerLimit.isPresent() && salaryUpperLimit.isPresent()) {
			parameter = ESearchParameters.SalaryRange;
		}
	}
	
	public String getEmployeeName() throws SearchParameterNonExistentException {
		if(employeeName.isEmpty()) {
			throw new SearchParameterNonExistentException("Employee name to search for does not exist!");
		}
		return employeeName.get();
	}
	
	public void setEmployeeName(String employeeName) {
		this.employeeName = Optional.of(employeeName);
	}
	
	public UUID getEmployeeID() throws SearchParameterNonExistentException {
		if(employeeID.isEmpty()) {
			throw new SearchParameterNonExistentException("Employee ID to search for does not exist!");
		}
		return employeeID.get();
	}
	
	public void setEmployeeID(UUID employeeID) {
		this.employeeID = Optional.of(employeeID);
	}
	
	public EJobPosition getJobPosition() throws SearchParameterNonExistentException {
		if(jobPosition.isEmpty()) {
			throw new SearchParameterNonExistentException("Employee JobPosition to search for does not exist!");
		}
		return jobPosition.get();
	}
	
	public void setJobPosition(EJobPosition jobPosition) {
		this.jobPosition = Optional.of(jobPosition);
	}
	
	public Double getSalaryLowerLimit() throws SearchParameterNonExistentException {
		if(salaryLowerLimit.isEmpty()) {
			throw new SearchParameterNonExistentException("Employee lower salary limit to search for does not exist!");
		}
		return salaryLowerLimit.get();
	}
	
	public void setSalaryLowerLimit(Double salaryLowerLimit) {
		this.salaryLowerLimit = Optional.of(salaryLowerLimit);
	}
	
	public Double getSalaryUpperLimit() throws SearchParameterNonExistentException {
		if(salaryUpperLimit.isEmpty()) {
			throw new SearchParameterNonExistentException("Employee upper salary limit to search for does not exist!");
		}
		return salaryUpperLimit.get();
	}
	
	public void setSalaryUpperLimit(Double salaryUpperLimit) {
		this.salaryUpperLimit = Optional.of(salaryUpperLimit);
	}
	
	
}
