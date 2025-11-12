package com.crud.op.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.crud.op.model.Employee;
import com.crud.op.repository.EmployeeRepository;

@Service

public class EmployeeServiceImpl implements EmployeeService {
	
	@Autowired
	private EmployeeRepository employeeRepository;

	@Override
	public List<Employee> getAllEmployees() {   // this will return the list of all employees to the controller
		// TODO Auto-generated method stub
		return employeeRepository.findAll();
	}

	@Override
	public void saveEmployee(Employee employee) {
		this.employeeRepository.save(employee);
		
	}
	
	@Override
	public Employee getEmployeeById(long id) {
		Optional<Employee>optional = employeeRepository.findById(id);
		Employee employee = null;
		if(optional.isPresent()) {
			employee = optional.get();
		} else {
			throw new RuntimeException("Employee not found for id :: " + id);
		}
		return employee;
	}
	
	public void deleteEmployeeById(long id) {
		this.employeeRepository.deleteById(id);
	}

	@Override
	public Page<Employee> findPaginated(int pageNo, int pageSize, Optional<String> sortField, Optional<String> sortDir) {
	    String sortBy = sortField.orElse("firstName");
	    String direction = sortDir.orElse("asc");

	    Sort sort = direction.equalsIgnoreCase(Sort.Direction.ASC.name())
	            ? Sort.by(sortBy).ascending()
	            : Sort.by(sortBy).descending();

	    Pageable pageable = PageRequest.of(pageNo - 1, pageSize, sort);
	    return this.employeeRepository.findAll(pageable);
	}

	//@Override
/*	public Page<Employee> findPaginated(int pageNo, int pageSize, Optional<String> sortField,
			Optional<String> sortDir) {
		// TODO Auto-generated method stub
		return null;
	}*/
}
