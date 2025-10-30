package com.sai.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sai.Model.Employee;
import com.sai.Service.EmployeeService;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
	@Autowired
	EmployeeService service;

	@PostMapping("/add")
	public String insertEle(@RequestBody Employee emp) {
		return service.addEmployee(emp);
	}

	@PutMapping("/update")
	public String updateTable(@RequestBody Employee emp) {
		return service.updateEmployee(emp);
	}

	@DeleteMapping("/del/{employeeId}")
	public String deleteEmp(@PathVariable int employeeId) {
		return service.deleteEmployee(employeeId);
	}

	@GetMapping("/get/{employeeId}")
	public Employee getEmp(@PathVariable int employeeId) {
		return service.getEmployee(employeeId);
	}

	@GetMapping("/getAlll")
	public List<Employee> getAll() {
		return service.getAllEmployees();
	}

	@GetMapping("/between/{intialSal}/{finalSal}")
	public List<Employee> getAllEmployeesBetween(@PathVariable int intialSal, @PathVariable int finalSal) {
		return service.getAllEmployeesBetween(intialSal, finalSal);
	}

	@GetMapping("/Desgn/{empDesgn}")
	public List<Employee> getAllEmpByDesgn(@PathVariable String empDesgn) {
		return service.getAllEmployeesByDesgn(empDesgn);
	}
}
