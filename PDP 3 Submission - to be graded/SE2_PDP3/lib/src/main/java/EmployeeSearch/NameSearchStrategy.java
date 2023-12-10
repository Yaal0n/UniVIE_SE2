package EmployeeSearch;

import java.util.ArrayList;
import java.util.List;

import Exceptions.SearchParameterNonExistentException;
import helpers.EmployeeSearchParameters;
import organization.Employee;

public class NameSearchStrategy implements EmployeeSearchStrategy {

	@Override
	public List<Employee> searchEmployees(EmployeeSearchParameters employeeParameters, List<Employee> employeesToSearch) throws SearchParameterNonExistentException {
		String nameToSearch = employeeParameters.getEmployeeName();
		List<Employee> foundEmployees = new ArrayList<Employee>();
		
		for(Employee employee:employeesToSearch) {
			if(employee.getEmployeeID().equals(nameToSearch)) {
				foundEmployees.add(employee);
			}
		}
		
		return foundEmployees;
	}

}
