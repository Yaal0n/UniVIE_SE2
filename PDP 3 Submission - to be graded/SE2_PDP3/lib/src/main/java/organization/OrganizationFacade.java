package organization;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import Exceptions.SearchParameterNonExistentException;
import externalSystem.EmployeeAdapter;
import externalSystem.ExternalEmployee;
import helpers.ESearchParameters;
import helpers.EmployeeSearchParameters;
import helpers.EJobPosition;

public class OrganizationFacade {
    private Map<UUID,Employee> employees;
    private Map<String, Department> departments;

    public OrganizationFacade(List<Employee> employees, List<Department> departments) {
        for(Employee employee:employees) {
        	this.employees.put(employee.getEmployeeID(), employee);
        }
        
        for(Department department:departments) {
        	this.departments.put(department.getName(), department);
        }
    }

    public void addEmployee(String name, EJobPosition position, double salary) {
        Employee newEmployee = new Employee(name, position, salary);
        employees.put(newEmployee.getEmployeeID(), newEmployee);
    }

    public void removeEmployee(UUID employeeID) throws SearchParameterNonExistentException {
        employees.remove(employeeID);
        removeEmployeeFromDepartment(employeeID);
    }

    private void removeEmployeeFromDepartment(UUID employeeID) throws SearchParameterNonExistentException {
		for(Map.Entry<String, Department> department:departments.entrySet()) {
			EmployeeSearchParameters searchParameters = new EmployeeSearchParameters();
			searchParameters.setEmployeeID(employeeID);
			
			ESearchParameters searchType = ESearchParameters.EmployeeID;
			
			List<Employee> foundEmployee = department.getValue().searchForEmployee(searchType, searchParameters);
			
			for(Employee employee:foundEmployee) {
				department.getValue().remove(employee);
			}
		}
	}

    public void assignEmployeeToDepartment(UUID employeeID, String departmentName) {
        Employee employeeToAdd = employees.get(employeeID);
        Department department = departments.get(departmentName);
        
        department.add(employeeToAdd);
    }

    public Employee getDepartmentManager(String departmentName) {
    	Department department = departments.get(departmentName);
    	return department.getManager();
    }

    public List<Employee> searchEmployeeInDepartment(EmployeeSearchParameters searchParameter, String departmentName) throws SearchParameterNonExistentException {
    	Department departmentToSearch = departments.get(departmentName);
    	ESearchParameters searchType = searchParameter.getParameter();
    	return departmentToSearch.searchForEmployee(searchType, searchParameter);
    }

    public String getEmployeeDataForExternalSystem(UUID employeeId) {
        Employee employee = employees.get(employeeId);
        
        if (employee != null) {
            ExternalEmployee externalEmployee = new EmployeeAdapter(employee);
            return externalEmployee.getEmployeeData();
        }
        
        return "{}";
    }
}
