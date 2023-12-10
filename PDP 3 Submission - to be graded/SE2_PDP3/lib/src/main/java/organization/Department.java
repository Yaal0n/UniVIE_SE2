package organization;

import java.util.ArrayList;
import java.util.List;

import EmployeeSearch.EmployeeSearchStrategy;
import EmployeeSearch.EmployeeSearcher;
import EmployeeSearch.IdSearchStrategy;
import EmployeeSearch.JobPositionSearchStrategy;
import EmployeeSearch.NameSearchStrategy;
import EmployeeSearch.SalaryRangeSearch;
import Exceptions.SearchParameterNonExistentException;
import helpers.ESearchParameters;
import helpers.EmployeeSearchParameters;

public class Department implements OrganizationComponent{
	private String name;
	private Employee manager;
	private List<OrganizationComponent> members;
	private EmployeeSearcher employeeSearcher;
	
	public Department(String name) {
		this.name = name;
		members = new ArrayList<OrganizationComponent>();
	}
	
	public void setManager(Employee manager) {
		this.manager = manager;
	}
	
	public List<Employee> searchForEmployee(ESearchParameters searchType, EmployeeSearchParameters searchParameters) throws SearchParameterNonExistentException{
		EmployeeSearchStrategy searchStrategy = null;
		
		switch (searchType) {
		case Name:
			searchStrategy = new NameSearchStrategy();
			break;
		case JobPosition:
			searchStrategy = new JobPositionSearchStrategy();
			break;
		case EmployeeID:
			searchStrategy = new IdSearchStrategy();
			break;
		case SalaryRange:
			searchStrategy = new SalaryRangeSearch();
			break;
		}
		
		employeeSearcher = new EmployeeSearcher(searchStrategy);
		return employeeSearcher.searchEmployees(searchParameters, members);
	}

	@Override
	public void add(OrganizationComponent member) {
		members.add(member);		
	}

	@Override
	public void remove(OrganizationComponent member) {
		if(members.contains(member)) {
			members.remove(member);	
		}
	}

	@Override
	public OrganizationComponent getOrganizationComponent(int memberIndex) {
		return members.get(memberIndex);
	}

	@Override
	public String getName() {
		return name;
	}

	public Employee getManager() {
		return manager;
	}

	public List<OrganizationComponent> getMembers() {
		return members;
	}
	
	
}
