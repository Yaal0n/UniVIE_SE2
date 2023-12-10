package EmployeeSearch;

import java.util.List;

import Exceptions.SearchParameterNonExistentException;
import helpers.EmployeeSearchParameters;
import organization.Employee;

public interface EmployeeSearchStrategy {
	public List<Employee> searchEmployees(EmployeeSearchParameters employeeParameters, List<Employee> employeesToSearch) throws SearchParameterNonExistentException;
}
