package externalSystem;
import com.google.gson.Gson;

import organization.Employee;

public class EmployeeAdapter implements ExternalEmployee {
	private Employee employee;
	
	public EmployeeAdapter(Employee employeeToConvert) {
		employee = employeeToConvert;
	}
	
	@Override
	public String getEmployeeData() {
		Gson gson = new Gson();
		return gson.toJson(employee);
	}
	

}
