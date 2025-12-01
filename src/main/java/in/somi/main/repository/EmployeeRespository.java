package in.somi.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.somi.main.entities.Employee;

public interface EmployeeRespository extends JpaRepository<Employee, Integer> {
	
}
