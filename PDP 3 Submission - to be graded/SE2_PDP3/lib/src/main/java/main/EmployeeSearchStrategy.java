package main;

import java.util.List;

public interface EmployeeSearchStrategy {
	public List<Employee> searchEmployees(EmployeeSearchParameters employeeParameters, List<Employee> employeesToSearch) throws SearchParameterNonExistentException;
}
