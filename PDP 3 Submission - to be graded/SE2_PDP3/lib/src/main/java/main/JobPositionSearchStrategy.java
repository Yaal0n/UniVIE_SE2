package main;

import java.util.ArrayList;
import java.util.List;


public class JobPositionSearchStrategy implements EmployeeSearchStrategy {

	@Override
	public List<Employee> searchEmployees(EmployeeSearchParameters employeeParameters, List<Employee> employeesToSearch) throws SearchParameterNonExistentException {
		JobPosition jobPositionToSearch = employeeParameters.getJobPosition();
		List<Employee> foundEmployees = new ArrayList<Employee>();
		
		for(Employee employee:employeesToSearch) {
			if(employee.getJobPosition().equals(jobPositionToSearch)) {
				foundEmployees.add(employee);
			}
		}
		
		return foundEmployees;
	}

}
