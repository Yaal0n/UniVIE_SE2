package EmployeeSearch;

import java.util.ArrayList;
import java.util.List;

import Exceptions.SearchParameterNonExistentException;
import helpers.EmployeeSearchParameters;
import helpers.EJobPosition;
import organization.Employee;


public class JobPositionSearchStrategy implements EmployeeSearchStrategy {

	@Override
	public List<Employee> searchEmployees(EmployeeSearchParameters employeeParameters, List<Employee> employeesToSearch) throws SearchParameterNonExistentException {
		EJobPosition jobPositionToSearch = employeeParameters.getJobPosition();
		List<Employee> foundEmployees = new ArrayList<Employee>();
		
		for(Employee employee:employeesToSearch) {
			if(employee.getJobPosition().equals(jobPositionToSearch)) {
				foundEmployees.add(employee);
			}
		}
		
		return foundEmployees;
	}

}
