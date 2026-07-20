package com.crud.op.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.crud.op.model.Employee;
import com.crud.op.service.EmployeeService;

@Controller
public class EmployeeController {
	
	@Autowired
	private EmployeeService employeeService;
	
	//display list of employees
	@GetMapping("/")
	public String viewHomePage(Model model) {
		//model.addAttribute("listEmployees", employeeService.getAllEmployees());
		//return "index";
		return findPaginated(1, Optional.of("firstName"), Optional.of("asc"),model);
	}
	
	@GetMapping("/showNewEmployeeForm")
	public String showNewEmployeeForm(Model model) {
		Employee employee = new Employee();
		model.addAttribute("employee", employee);
		return "new_employee";
	}
	
	@PostMapping("/saveEmployee")
	public String saveEmployee(@ModelAttribute("employee") Employee employee) {
		// save employee to database
		employeeService.saveEmployee(employee);
		return "redirect:/";
	}
	
	@GetMapping("/showFormForUpdate/{id}")
	public String showFormForUpdate(@PathVariable (value = "id") long id, Model model) {
		// get employee from the service
		Employee employee = employeeService.getEmployeeById(id);
		
		//set employee as a model attribute to pre-populate the form
		model.addAttribute("employee", employee);
		return "update_employee";
	}
	
	@GetMapping("/deleteEmployee/{id}")
	public String deleteEmployee(@PathVariable (value = "id")long id) {
		//call delete employee method
		
		this.employeeService.deleteEmployeeById(id);
		return "redirect:/";
	}
	
	@GetMapping("/employeeCount")
	@ResponseBody
	public String getEmployeeCount() {
		// quick endpoint to check total number of employees without opening the full list
		return "Total Employees: " + employeeService.getAllEmployees().size();
	}

	@GetMapping("/page/{pageNo}")
	public String findPaginated(@PathVariable(value = "pageNo") int pageNo,
	                            @RequestParam(value = "sortField", required = false) Optional<String> sortField,
	                            @RequestParam(value = "sortDir", required = false) Optional<String> sortDir,
	                            Model model) {

	    int pageSize = 4;

	    String sortFieldValue = sortField.orElse("firstName");
	    String sortDirValue = sortDir.orElse("asc");

	    Page<Employee> page = employeeService.findPaginated(pageNo, pageSize, Optional.of(sortFieldValue), Optional.of(sortDirValue));
	    List<Employee> listEmployees = page.getContent();

	    model.addAttribute("currentPage", pageNo);
	    model.addAttribute("totalPages", page.getTotalPages());
	    model.addAttribute("totalItems", page.getTotalElements());
	    model.addAttribute("sortField", sortFieldValue);
	    model.addAttribute("sortDir", sortDirValue);
	    model.addAttribute("reverseSortDir", sortDirValue.equals("asc") ? "desc" : "asc");
	    model.addAttribute("listEmployees", listEmployees);

	    return "index";
	}


}
