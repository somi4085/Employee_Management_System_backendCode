package in.somi.main.services;


import java.util.List;
import java.util.Optional;

import in.somi.main.entities.Employee;

public interface EmployeeServices  {
	
	public Employee addAllEmp(Employee emp);
	
	public List<Employee> getAllEmp();
	
	public Optional<Employee> getById(int id);
	
	public Employee updateEmpDetail(int id, Employee newEmp);
	
	public void deleteEmpDetail(int id);
}
