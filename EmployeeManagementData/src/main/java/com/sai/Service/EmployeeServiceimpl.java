package com.sai.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sai.Model.Employee;
import com.sai.Repository.EmployeeRepository;

@Service
public class EmployeeServiceimpl implements EmployeeService{
   @Autowired
   EmployeeRepository repo; 
	@Override
	public String addEmployee(Employee emp) {
		repo.save(emp); //here in JpaRepository add is named with save method
	
		return "added successfully";
	}

	@Override
	public String updateEmployee(Employee emp) {
		repo.save(emp);//for update also used same method 
		return "update Successfully";
	}

	
	  @Override 
	  public String deleteEmployee(int employeeId) {
		  repo.deleteById(employeeId);//according to our requirement 
	  return  "deleted Successfully";
			  }
	 

	@Override
	public Employee getEmployee(int employeeId) {
       
		return repo.findById(employeeId).get();
	}

	@Override
	public List<Employee> getAllEmployees() {
		
		return repo.findAll();
	}

	@Override
	public List<Employee> getAllEmployeesBetween(int intialSal, int finalSal) {
		
		return repo.findByEmpSalBetween(intialSal, finalSal);
	}

	@Override
	public List<Employee> getAllEmployeesByDesgn(String empDesgn) {
		
		return repo.findByEmpDesgn(empDesgn);
	}
	


}
