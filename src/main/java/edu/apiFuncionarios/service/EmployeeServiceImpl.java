package edu.apiFuncionarios.service;

import edu.apiFuncionarios.dao.EmployeeRepository;
import edu.apiFuncionarios.entity.Employee;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }


    // Create e update
    @Override
    @Transactional
    public Employee save(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public List<Employee> getAll() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee getById(int id) {
        Optional<Employee> optionalEmployee = employeeRepository.findById(id);

        if(optionalEmployee.isEmpty()){
            throw new RuntimeException("Não foi possível encontrar o employee");
        }

        return optionalEmployee.get();
    }

    @Override
    @Transactional
    public String deleteById(int id) {

        Optional<Employee> optionalEmployee = employeeRepository.findById(id);

        if(optionalEmployee.isEmpty()){
            throw new RuntimeException("Não foi possível encontrar o employee");
        }

        employeeRepository.deleteById(id);

        return "funcionario deletado";
    }
}
