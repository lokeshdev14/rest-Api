package com.lokesh.rest.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.lokesh.rest.entity.Employee;
@Transactional
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long>{

	
	public Optional<Employee> findByEmail(String email);

	public List<Employee> findByDeptAndGender(String dept, String gender);

	public List<Employee> findByDeptOrGender(String dept, String gender);

	public List<Employee> findBySalaryBetween(double minSalary,double maxSalary);

	public List<Employee> findBySalaryGreaterThan(double maxSalary);

	public List<Employee> findBySalaryLessThan(double minSalary);

	public List<Employee> findByNameContaining(String name);

	public Long countByDept(String dept);


	

	public void deleteByEmail(String email);

	public boolean existsByEmail(String email);

}
