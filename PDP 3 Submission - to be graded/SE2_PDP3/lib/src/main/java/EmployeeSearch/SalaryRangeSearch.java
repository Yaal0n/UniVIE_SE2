package EmployeeSearch;

import java.util.ArrayList;
import java.util.List;

import Exceptions.SearchParameterNonExistentException;
import helpers.EmployeeSearchParameters;
import organization.Employee;

public class SalaryRangeSearch implements EmployeeSearchStrategy{

	@Override
	public List<Employee> searchEmployees(EmployeeSearchParameters employeeParameters, List<Employee> employeesToSearch) throws SearchParameterNonExistentException {
		double lowerSalaryRange = employeeParameters.getSalaryLowerLimit();
		double upperSalaryRange = employeeParameters.getSalaryUpperLimit();
		List<Employee> foundEmployees = new ArrayList<Employee>();
		
		for(Employee employee:employeesToSearch) {
			if(employee.getSalary() >= lowerSalaryRange && employee.getSalary() <= upperSalaryRange) {
				foundEmployees.add(employee);
			}
		}
		
		return foundEmployees;
	}

}
