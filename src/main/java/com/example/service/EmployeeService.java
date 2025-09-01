package com.example.service;


import com.example.dto.Employee;
import com.example.exception.EmployeeException;
import com.example.mapping.EmployeeMap;
import com.example.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    EmployeeRepository repository;

    EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public Employee createEmployee(Employee employee) {
        return EmployeeMap.INSTANCE.toDTO(repository.save(EmployeeMap.INSTANCE.toModel(employee)));
    }

    public Employee getEmployee(Long id) {
        return EmployeeMap.INSTANCE.toDTO(repository.findById(id)
                .orElseThrow(() -> new EmployeeException("Employee Not Found", "301", "Employee Not Found")));
    }
}
