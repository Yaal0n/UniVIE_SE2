package EmployeeSearch;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import Exceptions.SearchParameterNonExistentException;
import helpers.EmployeeSearchParameters;
import organization.Employee;

public class IdSearchStrategy implements EmployeeSearchStrategy {


	@Override
	public List<Employee> searchEmployees(EmployeeSearchParameters employeeParameters, List<Employee> employeesToSearch) throws SearchParameterNonExistentException {
		UUID idToSearch = employeeParameters.getEmployeeID();
		List<Employee> foundEmployees = new ArrayList<Employee>();
		
		for(Employee employee:employeesToSearch) {
			if(employee.getEmployeeID().equals(idToSearch)) {
				foundEmployees.add(employee);
			}
		}
		
		return foundEmployees;
	}

}
