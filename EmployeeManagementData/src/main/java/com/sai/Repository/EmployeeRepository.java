package com.sai.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sai.Model.Employee;


//here we use extends why Employeerepository and Jpa Respository both are 
//Interfaces so we use extends keyword 
//JpaRepository is subclass of the crudRepository 
//Curd repository performs only crud operations like insertion deletion,update
//So JpaRepository provides so more rather than curd 
//so we need to use add,delete,method in repo by using JpaRepository
public interface EmployeeRepository extends JpaRepository<Employee, Integer>{


	public  List<Employee> findByEmpSalBetween(int intialSal,int finalSal);

	public  List<Employee> findByEmpDesgn(String empDesgn);

}
