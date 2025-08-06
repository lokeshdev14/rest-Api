
package com.lokesh.rest.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lokesh.rest.entity.Employee;
import com.lokesh.rest.repository.EmployeeRepository;

@Service
public class EmployeeService {
@Autowired
 private EmployeeRepository employeeRepository;
  public static final List<String> ALLOWED_DEPARTMENTS=List.of("HR","FINANCE","IT");
  public void validateDepartment(String dept)
  {
	  if(!ALLOWED_DEPARTMENTS.contains(dept))
	  {
		  throw new IllegalArgumentException("Invalid department! Allowed values are :HR,FINANCE,IT");
	  }
  }
public Employee saveEmployeeData(Employee employee) {
	
	validateDepartment(employee.getDept());
	return employeeRepository.save(employee);
	
}

public List<Employee> saveEmployeesData(List<Employee> employees) {
	
	return employeeRepository.saveAll(employees);
}

public Optional<Employee> getEmpById(Long id) {
	
	return employeeRepository.findById(id);
}
public Optional<Employee> getEmpByEmail(String email) {
	
	return employeeRepository.findByEmail(email);
}

public List<Employee> getEmpByDeptAndGender(String dept, String gender) {
	
	return employeeRepository.findByDeptAndGender(dept,gender);
}
public List<Employee> getEmpByDeptOrGender(String dept, String gender) {
	
	return employeeRepository.findByDeptOrGender(dept,gender);
}

public List<Employee> getEmpSalaryBetween(double min, double max) {
	
	return employeeRepository.findBySalaryBetween(min,max);
}

public List<Employee> getMaxSalaryEmp(double maxSalary) {
	// TODO Auto-generated method stub
	return employeeRepository.findBySalaryGreaterThan(maxSalary);
}

public List<Employee> getMinSalaryEmp(double minSalary) {
	return employeeRepository.findBySalaryLessThan(minSalary);
}

public List<Employee> getEmpByNameContains(String name) {
	return employeeRepository.findByNameContaining(name);
}

public Long getEmpCountByDept(String dept) {
	return employeeRepository.countByDept(dept);
}

public boolean existsByEmail(String email) {
	return employeeRepository.existsByEmail(email);}

public boolean deleteById(Long id) {
	boolean status=employeeRepository.existsById(id);
	if(status)
	{
		employeeRepository.deleteById(id);
		return true;
	}
	else
	{
		return false;
	}
}

public boolean deleteByEmail(String email) {
	boolean status=employeeRepository.existsByEmail(email);
	if(status)
	{
		
		employeeRepository.deleteByEmail(email);
		return true;
	}
	else
	{
		return false;
	}
}

public Optional<Employee> updateEmployee(Long id, Employee newEmployee) {
	Optional<Employee> optionalEmployee=employeeRepository.findById(id);
	if(optionalEmployee.isPresent())
	{
		Employee employee=optionalEmployee.get();
		employee.setName(newEmployee.getName());
		employee.setDept(newEmployee.getDept());
		employee.setEmail(newEmployee.getEmail());
		employee.setGender(newEmployee.getGender());
		employee.setSalary(newEmployee.getSalary());
		employeeRepository.save(employee);
		return Optional.of(employee);
		}
	else
	{
		return Optional.empty();
	}
		
	
		
	}

public boolean deleteAllEmployee() {
	long count=employeeRepository.count();
	if(count>0)
	{
		employeeRepository.deleteAll();
		return true;
	}
	else
	{
		return false;
	}
	
}

public Optional<Employee> partialUpdateEmp(Long id, Map<String, Object> updates) {
	Optional<Employee> optionalEmp=employeeRepository.findById(id);
	if(optionalEmp.isPresent())
	{
		Employee existingEmployee=optionalEmp.get();
		updates.forEach((key,value)->
		{
			switch (key) {
			case "name": 
				       existingEmployee.setName((String) value);
				       break;
			case "gender": 
			           existingEmployee.setGender((String) value);
			           break;
			case "salary": 
			       existingEmployee.setSalary((Double) value);
			       break;   
			case "dept": 
			       existingEmployee.setDept((String) value);
			       break; 
			case "email": 
			       existingEmployee.setEmail((String) value);
			       break;               
			       
			default:
				throw new IllegalArgumentException("Unexpected value: " + key);
			}
		});
		return Optional.of(existingEmployee);
	}
	else
	{
	    return Optional.empty()	;
	}
}
}

