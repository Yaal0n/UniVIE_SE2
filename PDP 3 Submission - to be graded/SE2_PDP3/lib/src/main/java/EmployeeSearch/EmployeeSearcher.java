package EmployeeSearch;

import java.util.ArrayList;
import java.util.List;

import Exceptions.SearchParameterNonExistentException;
import helpers.EmployeeSearchParameters;
import organization.Employee;
import organization.OrganizationComponent;

public class EmployeeSearcher {
	private EmployeeSearchStrategy searchStrategy;

	public EmployeeSearcher(EmployeeSearchStrategy strategy) {
		searchStrategy = strategy;
	}
	
	public void setSearchStrategy(EmployeeSearchStrategy strategy) {
		searchStrategy = strategy;
	}
	
	public List<Employee> searchEmployees(EmployeeSearchParameters employeeParameters, List<OrganizationComponent> departmentMembers) throws SearchParameterNonExistentException {
		List<Employee> employeesToSearch = new ArrayList<Employee>();
		
		for(OrganizationComponent member:departmentMembers) {
			if(member instanceof Employee) {
				employeesToSearch.add((Employee) member);
			}
		}
		
		return searchStrategy.searchEmployees(employeeParameters, employeesToSearch);
	}
}
