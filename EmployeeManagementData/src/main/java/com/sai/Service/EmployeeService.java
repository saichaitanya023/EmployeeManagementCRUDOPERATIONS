package com.sai.Service;

import java.util.List;

import com.sai.Model.Employee;

public interface EmployeeService {

	public abstract String addEmployee(Employee emp);

	public abstract String updateEmployee(Employee emp);

	public abstract String deleteEmployee(int employeeId);

	public abstract Employee getEmployee(int employeeId);

	public abstract List<Employee> getAllEmployees();

	public abstract List<Employee> getAllEmployeesBetween(int intialSal, int finalSal);

	public abstract List<Employee> getAllEmployeesByDesgn(String empDesgn);

}
