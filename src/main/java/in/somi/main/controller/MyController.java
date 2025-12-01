package in.somi.main.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.somi.main.entities.Employee;
import in.somi.main.services.EmployeeServices;

@RestController
public class MyController {
	
	@Autowired
	private EmployeeServices employeeServices;
	
	@PostMapping("/emp")
	public Employee addAllEmp(@RequestBody Employee emp) {
		
		return employeeServices.addAllEmp(emp);
	}
	
	
	@GetMapping("/emp")
	public List<Employee> getAllemp(){
		
		return employeeServices.getAllEmp();
	}
	
	
	@GetMapping("/emp/{id}")
	public ResponseEntity<Employee> getEmpDetails(@PathVariable int id){
		
		Employee emp = employeeServices.getById(id).orElse(null);
		
		if(emp!=null) {
			return ResponseEntity.ok().body(emp);
		}
		
		else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@PutMapping("/emp/{id}")
	public ResponseEntity<Employee> updateEmpDetail(@PathVariable int id, @RequestBody Employee emp){
		
		Employee empUpdated = employeeServices.updateEmpDetail(id, emp);
		if(empUpdated!=null) {
			return ResponseEntity.ok().body(empUpdated);
		}
		else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping("/emp/{id}")
	public ResponseEntity<Void> deleteEmp(@PathVariable int id){
		employeeServices.deleteEmpDetail(id);
		return ResponseEntity.noContent().build();
	}
	
}
