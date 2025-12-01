package in.somi.main.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import in.somi.main.entities.Employee;
import in.somi.main.repository.EmployeeRespository;

@Service
public class EmployeeServicesImpl implements EmployeeServices{
	
	@Autowired
	private EmployeeRespository employeeRespository;

	@Override
	public Employee addAllEmp(Employee emp) {
		
		return employeeRespository.save(emp);
	}

	
	@Override
	public List<Employee> getAllEmp() {
		return employeeRespository.findAll();
	}


	@Override
	public Optional<Employee> getById(int id) {
		
		return employeeRespository.findById(id);
	}


	@Override
	public Employee updateEmpDetail(int id, Employee newEmp) {
		
		Employee empData = employeeRespository.findById(id).orElse(null);
		
		if(empData!=null) {
			return employeeRespository.save(newEmp);
		}
		else {
			return null;
		}
	}


	@Override
	public void deleteEmpDetail(int id) {
		 employeeRespository.deleteById(id);
	}

}
