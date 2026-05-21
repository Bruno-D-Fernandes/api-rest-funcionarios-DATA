package edu.apiFuncionarios.dao;

import edu.apiFuncionarios.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

}
