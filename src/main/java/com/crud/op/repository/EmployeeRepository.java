package com.crud.op.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.crud.op.model.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
