package com.rvz.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rvz.app.entity.Employee;
import com.rvz.app.repo.EmployeeRepo;

@CrossOrigin(origins = "http://localhost:5173/")
@RestController
@RequestMapping("api/dock")
public class MyController {

	@Autowired
	private EmployeeRepo fRepo;

	@GetMapping
	public List<Employee> getSomeNames() {
		return fRepo.findAll();
	}

	@PostMapping
	public Employee addFruit(@RequestBody Employee fruit) {
		return fRepo.save(fruit);
	}

	@PutMapping("/{employeeId}")
	public ResponseEntity<Employee> updateFruit(@PathVariable int eId, @RequestBody Employee emp) {

		if (fRepo.findById(eId)==null) {
			return ResponseEntity.notFound().build();
		}

		emp.setEmployeeId(eId); 
		Employee updated = fRepo.save(emp);

		return ResponseEntity.ok(updated);
	}

}
