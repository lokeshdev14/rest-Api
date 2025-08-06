package com.lokesh.rest.controller;


import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import com.lokesh.rest.entity.Employee;
import com.lokesh.rest.errorrespose.ErrorResponse;
import com.lokesh.rest.service.EmployeeService;

import jakarta.validation.Valid;



@RestController
public class EmployeeController {
	@Autowired
	private EmployeeService employeeService;
	@GetMapping("/employee/{id}")
	public ResponseEntity<?> getEmpById(@PathVariable("id") Long id)
	{
		Optional<Employee> optionalEmployee=employeeService.getEmpById(id);
		ErrorResponse errorResponse=new ErrorResponse();
		if(optionalEmployee.isPresent())
		{
			Employee employee=optionalEmployee.get();
			return ResponseEntity.status(HttpStatus.OK)
					             .header("info", "Employee Is found")
					             .body(employee);
		}
		else
		{
			errorResponse.setTimestamp(LocalDateTime.now());
			errorResponse.setErrorMessage("Employee Not found For id "+id);
			errorResponse.setStatuscode(HttpStatus.NOT_FOUND.value());
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					             .header("info", "Employee Not found at id"+id)
					             .body(errorResponse);
		}
	}
	@GetMapping("/employeebyemail/{email}")
	public ResponseEntity<?> getEmpByEmail(@PathVariable("email") String email)
	{
		Optional<Employee> optionalEmployee=employeeService.getEmpByEmail(email);
		ErrorResponse errorResponse=new ErrorResponse();
		if(optionalEmployee.isPresent())
		{
			Employee employee=optionalEmployee.get();
			return ResponseEntity.status(HttpStatus.OK)
					             .header("info", "Employee Is found")
					             .body(employee);
		}
		else
		{
			errorResponse.setTimestamp(LocalDateTime.now());
			errorResponse.setErrorMessage("Employee Not found For email id "+email);
			errorResponse.setStatuscode(HttpStatus.NOT_FOUND.value());
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					             .header("info", "Employee Not found at email id"+email)
					             .body(errorResponse);
		}
	}
	
	@GetMapping("/getempbydeptandgender")
	public ResponseEntity<List<Employee>> getEmpByDeptAndGender(@RequestParam String dept,String gender )
	{
		List<Employee> employees=employeeService.getEmpByDeptAndGender(dept,gender);
		return ResponseEntity.status(HttpStatus.OK)
				             .header("info", "Employees details of department "+dept +"and gender "+gender+"retived" )
				             .body(employees);
	}
	@GetMapping("/getempbydeptorgender")
	public ResponseEntity<List<Employee>> getEmpByDeptOrGender(@RequestParam String dept,String gender )
	{
		List<Employee> employees=employeeService.getEmpByDeptOrGender(dept,gender);
		return ResponseEntity.status(HttpStatus.OK).header("info", "Employees details of department "+dept +"and gender "+gender+"retived" ).body(employees);
	}
	
	@GetMapping("/getempsalarybetween")
	public ResponseEntity<List<Employee>> getEmpSalaryBetween(@RequestParam double min,double max )
	{
		List<Employee> employees=employeeService.getEmpSalaryBetween(min,max);
		return ResponseEntity.status(HttpStatus.OK).header("info", "Employees details of salary between "+min +"and "+max+"retimaxved" ).body(employees);
	}
	@GetMapping("/getmaxsalaryemp")
	public ResponseEntity<List<Employee>> getMaxSalaryEmp(@RequestParam double maxSalary )
	{
		List<Employee> employees=employeeService.getMaxSalaryEmp(maxSalary);
		return ResponseEntity.status(HttpStatus.OK).header("info", "Employees details of salary greater than "+maxSalary ).body(employees);
	}
	@GetMapping("/getminsalaryemp")
	public ResponseEntity<List<Employee>> getMinSalaryEmp(@RequestParam double minSalary )
	{
		List<Employee> employees=employeeService.getMinSalaryEmp(minSalary);
		return ResponseEntity.status(HttpStatus.OK).header("info", "Employees details of salary greater than "+minSalary ).body(employees);
	}
	@GetMapping("/getempbynamecontains")
	public ResponseEntity<List<Employee>> getEmpByNameContains(@RequestParam String name )
	{
		List<Employee> employees=employeeService.getEmpByNameContains(name);
		return ResponseEntity.status(HttpStatus.OK).header("info", "Employees details which contains name"+name ).body(employees);
	}
	@GetMapping("/getempcountbydept")
	public ResponseEntity<Long> getEmpCountByDept(@RequestParam String dept )
	{
		Long count=employeeService.getEmpCountByDept(dept);
		return ResponseEntity.status(HttpStatus.OK).header("info", "Count of employees of dept name "+dept ).body(count);
	}
	
	@GetMapping("/existsbyemail")
	public ResponseEntity<Boolean> existsByEmail(@RequestParam String email)
	{
		boolean exists=employeeService.existsByEmail(email);
		return ResponseEntity.status(HttpStatus.OK).header("info", "Email exists ").body(exists);
	}
	
	@DeleteMapping("/deletebyid/{id}")
	public ResponseEntity<?> deleteById(@PathVariable("id") Long id)
	{
		ErrorResponse errorResponse=new ErrorResponse();
		boolean exists=employeeService.deleteById(id);
		if(exists)
		{
			return ResponseEntity.status(HttpStatus.NO_CONTENT).header("info", "succesfully deleted").build();
		}
		else
		{
			errorResponse.setTimestamp(LocalDateTime.now());
			errorResponse.setErrorMessage("Employee Not found For id "+id);
			errorResponse.setStatuscode(HttpStatus.NOT_FOUND.value());
			return ResponseEntity.status(HttpStatus.NOT_FOUND).header("info", "Employee Not found at id"+id).body(errorResponse);
		}
	}

	@PatchMapping("/employee/{id}")
	public ResponseEntity<?> partialUpdate(@PathVariable("id") Long id,@RequestBody Map<String,Object> updates)
	{
		ErrorResponse errorResponse=new ErrorResponse();
		Optional<Employee> optionalEmp=employeeService.partialUpdateEmp(id,updates);
		if(optionalEmp.isPresent())
		{
			Employee employee=optionalEmp.get();
			return ResponseEntity.status(HttpStatus.OK)
					             .header("info", "updated succesfully")
					             .body(employee);
		}  
		else
		{
			errorResponse.setTimestamp(LocalDateTime.now());
			errorResponse.setErrorMessage("Employee Not found  ");
			errorResponse.setStatuscode(HttpStatus.NOT_FOUND.value());
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					             .header("info", "Employee Not found ")
					             .body(errorResponse);
		}
		
	}
	@DeleteMapping("/deletebyemail/{email}")
	public ResponseEntity<?> deleteByEmail(@PathVariable("email") String email)
	{
		ErrorResponse errorResponse=new ErrorResponse();
		boolean exists=employeeService.deleteByEmail(email);
		if(exists)
		{
			return ResponseEntity.status(HttpStatus.NO_CONTENT)
					             .header("info", "succesfully deleted")
					             .build();
		}
		else
		{
			errorResponse.setTimestamp(LocalDateTime.now());
			errorResponse.setErrorMessage("Employee Not found For email "+email);
			errorResponse.setStatuscode(HttpStatus.NOT_FOUND.value());
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					             .header("info", "Employee Not found at email"+email)
					             .body(errorResponse);
		}
	}
	@DeleteMapping("/deleteAllEmployee")
	public ResponseEntity<?> deleteAllEmployee()
	{
		ErrorResponse errorResponse=new ErrorResponse();
		boolean status=employeeService.deleteAllEmployee();
		if(status)
		{
			return ResponseEntity.status(HttpStatus.NO_CONTENT)
					             .header("info", "succesfully deleted")
					             .build();
		}
		else
		{
			errorResponse.setTimestamp(LocalDateTime.now());
			errorResponse.setErrorMessage("Employee Not table found or data found");
			errorResponse.setStatuscode(HttpStatus.NOT_FOUND.value());
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					             .header("info", "Employee Not found ")
					             .body(errorResponse);
		}
	}
	@PutMapping("/udateEmployee/{id}")
	public ResponseEntity<?> updateEmployee(@PathVariable("id") Long id,@RequestBody Employee newEmployee)
	{
		ErrorResponse errorResponse=new ErrorResponse();	
		Optional<Employee> optionalEmployee=employeeService.updateEmployee(id,newEmployee);
		if(optionalEmployee.isPresent())
		{
			Employee employee=optionalEmployee.get();
			return ResponseEntity.status(HttpStatus.OK)
					             .header("info", "Data successfully updated at id"+id)
					             .body(employee);
		}
		else
		{
			errorResponse.setTimestamp(LocalDateTime.now());
			errorResponse.setErrorMessage("Employee Not found For id "+id);
			errorResponse.setStatuscode(HttpStatus.NOT_FOUND.value());
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					             .header("info", "Employee Not found at id"+id)
					             .body(errorResponse);
		}
		
	}
	
     @PostMapping("/saveemployee")
     public ResponseEntity<EntityModel<Employee>> saveEmployeeData(@Valid 
    		                                                       @RequestBody Employee employee)
    		                                                       
     {
    	
    	 Employee emp=employeeService.saveEmployeeData(employee);
    	 EntityModel<Employee> entityModel=EntityModel.of(emp);
    	 
    	 entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).updateEmployee(emp.getId(),new Employee()))
		         .withRel("put "));
    	 
    	 entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).partialUpdate(emp.getId(),new HashMap<>()))
		         .withRel("patch"));
    	 
    	 entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).deleteById(emp.getId()))
    			         .withRel("DeleteBy Id"));
    	 
    	 entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).deleteAllEmployee())
		         .withRel("Delete All"));
    	 
    	 entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).deleteByEmail(emp.getEmail()))
		         .withRel("DeleteByEmail"));
    	 
    	 entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).getEmpByDeptAndGender(emp.getDept(),emp.getGender()))
		         .withRel("GetEmpByDeptAndGender"));
    	 
    	 entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).getEmpByDeptOrGender(emp.getDept(),emp.getGender()))
		         .withRel("GetEmpByDeptOrGender"));
    	 
    	 entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).getEmpByEmail(emp.getEmail()))
		         .withRel("Get Employee By Email"));
    	 
    	 entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).getEmpByNameContains(emp.getName()))
		         .withRel("Get Employee By FirstName or Last Name"));
    	 
    	 entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).getEmpCountByDept(emp.getDept()))
		         .withRel("Get Count of Employee By Department"));
    	 
    	 entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).getEmpSalaryBetween(emp.getSalary(),emp.getSalary()))
		         .withRel("Get Employee Salary between"));
    	 
    	 entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).getMaxSalaryEmp(emp.getSalary()))
		         .withRel("Get Employee By max salary"));
    	 
    	 entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).getMinSalaryEmp(emp.getSalary()))
		         .withRel("Get Employee By Min Salary"));
    	 
    	 entityModel.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(EmployeeController.class).getEmpById(emp.getId()))
		         .withSelfRel());
    	 
    	 return ResponseEntity.status(HttpStatus.CREATED)
    			              .header("info", "data saved successfully")
    			              .body(entityModel);
     }
     @PostMapping("/saveallemployees")
     public ResponseEntity<List<Employee>> saveEmployeesData(@RequestBody List<Employee> employees)
     {
    	 List<Employee> emps=employeeService.saveEmployeesData(employees);
    	 return ResponseEntity.status(HttpStatus.CREATED)
    			              .header(" mulltiple info", "multiple employees detatils saved successfully")
    			              .body(emps);
     }
	
}
