package com.crud.op.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;

import com.crud.op.model.Employee;

public interface EmployeeService {
	List<Employee> getAllEmployees();
	void saveEmployee(Employee employee);
	Employee getEmployeeById(long id);
	void deleteEmployeeById(long id);
	Page<Employee> findPaginated(int pageNo, int pageSize, Optional<String> sortField, Optional<String> sortDir);
	//Page<Employee> findPaginated(int pageNo, int pageSize, String sortField, String sortDirection);

}
